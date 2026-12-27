package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.QuickAckDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
public final class wpa extends ii0 implements a38 {
    public static final jv3 M = new jv3("mediaSendQueue");
    public static final ThreadPoolExecutor N;
    public static volatile wpa[] O;
    public final fv6 H;
    public final HashMap I;
    public final HashMap J;
    public final dr K;
    public final HashMap L;
    public final HashMap a;
    public final SparseArray b;
    public final SparseArray c;
    public final SparseArray d;
    public final SparseArray e;
    public final fv6 f;
    public final fv6 h;
    public final HashMap n;
    public final HashMap r;
    public final HashMap s;
    public final HashMap w;
    public final fv6 x;
    public final HashMap y;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        N = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        O = new wpa[4];
    }

    public wpa(int i) {
        super(i);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseArray();
        this.d = new SparseArray();
        this.e = new SparseArray();
        this.f = new fv6();
        this.h = new fv6();
        this.n = new HashMap();
        this.r = new HashMap();
        this.s = new HashMap();
        this.w = new HashMap();
        this.x = new fv6();
        this.y = new HashMap();
        this.H = new fv6();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = new dr(new c89(this, (byte) 13));
        this.L = new HashMap();
        an.h3(new yja(this, (byte) 7));
    }

    public static void A0(TLRPC.Message message, SerializedData serializedData) {
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia == null) {
            new TLRPC.TL_messageMediaEmpty().serializeToStream(serializedData);
        } else {
            messageMedia.serializeToStream(serializedData);
        }
        String str = message.message;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        serializedData.writeString(str);
        String str3 = message.attachPath;
        if (str3 != null) {
            str2 = str3;
        }
        serializedData.writeString(str2);
        int size = message.entities.size();
        serializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            message.entities.get(i).serializeToStream(serializedData);
        }
    }

    public static wpa B(int i) {
        wpa wpaVar;
        wpa wpaVar2 = O[i];
        if (wpaVar2 == null) {
            synchronized (wpa.class) {
                wpaVar = O[i];
                if (wpaVar == null) {
                    wpa[] wpaVarArr = O;
                    wpa wpaVar3 = new wpa(i);
                    wpaVarArr[i] = wpaVar3;
                    wpaVar = wpaVar3;
                }
            }
            return wpaVar;
        }
        return wpaVar2;
    }

    public static String C(k5 k5Var, TLRPC.PhotoSize photoSize, Bitmap[] bitmapArr, boolean z, boolean z2) {
        String str;
        if (photoSize == null || photoSize.location == null) {
            return null;
        }
        PointF W1 = wf2.W1(photoSize.w, photoSize.h, 0, 0);
        if (bitmapArr != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                hk4.I(k5Var.a);
                File M2 = hk4.M(photoSize, null, z2, true);
                FileInputStream fileInputStream = new FileInputStream(M2);
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                float max = Math.max(options.outWidth / W1.x, options.outHeight / W1.y);
                if (max < 1.0f) {
                    max = 1.0f;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = (int) max;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                FileInputStream fileInputStream2 = new FileInputStream(M2);
                bitmapArr[0] = BitmapFactory.decodeStream(fileInputStream2, null, options);
                fileInputStream2.close();
            } catch (Throwable unused) {
            }
        }
        Locale locale = Locale.US;
        if (z) {
            str = "%d_%d@%d_%d_b";
        } else {
            str = "%d_%d@%d_%d";
        }
        return String.format(locale, str, Long.valueOf(photoSize.location.volume_id), Integer.valueOf(photoSize.location.local_id), Integer.valueOf((int) (W1.x / an.p)), Integer.valueOf((int) (W1.y / an.p)));
    }

    public static long D() {
        long j = 0;
        while (j == 0) {
            j = Utilities.b.nextLong();
        }
        return j;
    }

    public static TLRPC.PhotoSize F(ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
                if (photoSize != null && !(photoSize instanceof TLRPC.TL_photoPathSize) && !(photoSize instanceof TLRPC.TL_photoSizeEmpty) && photoSize.location != null) {
                    if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                        return photoSize;
                    }
                    TLRPC.TL_photoSize_layer127 tL_photoSize_layer127 = new TLRPC.TL_photoSize_layer127();
                    tL_photoSize_layer127.type = photoSize.type;
                    tL_photoSize_layer127.w = photoSize.w;
                    tL_photoSize_layer127.h = photoSize.h;
                    tL_photoSize_layer127.size = photoSize.size;
                    byte[] bArr = photoSize.bytes;
                    tL_photoSize_layer127.bytes = bArr;
                    if (bArr == null) {
                        tL_photoSize_layer127.bytes = new byte[0];
                    }
                    TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                    tL_photoSize_layer127.location = tL_fileLocation_layer82;
                    TLRPC.FileLocation fileLocation = photoSize.location;
                    tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                    tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                    tL_fileLocation_layer82.local_id = fileLocation.local_id;
                    tL_fileLocation_layer82.secret = fileLocation.secret;
                    return tL_photoSize_layer127;
                }
            }
            return null;
        }
        return null;
    }

    public static CharSequence G(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        CharSequence q1 = an.q1(charSequence);
        if (q1.length() == 0) {
            return q1;
        }
        while (charSequence.length() > 0 && charSequence.charAt(0) == '\n') {
            charSequence = charSequence.subSequence(1, charSequence.length());
        }
        while (charSequence.length() > 0 && charSequence.charAt(charSequence.length() - 1) == '\n') {
            charSequence = charSequence.subSequence(0, charSequence.length() - 1);
        }
        return charSequence;
    }

    public static void J(java.util.ArrayList r86, final long r87, boolean r89, boolean r90, boolean r91, final defpackage.k5 r92, long r93, final defpackage.vh7 r95, final org.telegram.tgnet.TLRPC.TL_inputPollAnswer r96, final defpackage.vh7 r97, final defpackage.vh7 r98, final boolean r99, final int r100, final int r101, final org.telegram.tgnet.tl.TL_stories.StoryItem r102, final defpackage.gx1 r103, final defpackage.hna r104, final long r105, final boolean r107, final long r108, final long r110, final defpackage.kk7 r112, final defpackage.gz8 r113, boolean r114, defpackage.hk3 r115, final boolean r116) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.J(java.util.ArrayList, long, boolean, boolean, boolean, k5, long, vh7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, vh7, vh7, boolean, int, int, org.telegram.tgnet.tl.TL_stories$StoryItem, gx1, hna, long, boolean, long, long, kk7, gz8, boolean, hk3, boolean):void");
    }

    public static void Q(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, vh7 vh7Var, vh7 vh7Var2, gx1 gx1Var, boolean z, int i, int i2, hna hnaVar, long j2, long j3, long j4) {
        if (arrayList != null && !arrayList.isEmpty()) {
            r7c r7cVar = new r7c();
            int i3 = 0;
            r7cVar.rtl = false;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    r7cVar.blocks.add(pageBlock);
                }
            }
            if (!r7cVar.blocks.isEmpty()) {
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    r7cVar.photos.addAll(arrayList2);
                }
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    r7cVar.documents.addAll(arrayList3);
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                ArrayList<TL_iv.PageBlock> arrayList5 = r7cVar.blocks;
                int size2 = arrayList5.size();
                while (i3 < size2) {
                    TL_iv.PageBlock pageBlock2 = arrayList5.get(i3);
                    i3++;
                    j(pageBlock2, identityHashMap);
                }
                upa c = upa.c(null, null, null, null, null, null, null, null, null, null, j, null, vh7Var, vh7Var2, null, true, null, null, null, null, z, i, i2, 0, null, null, false, false);
                c.a0 = r7cVar;
                c.b0 = arrayList4;
                c.J = gx1Var;
                c.K = hnaVar;
                c.Q = j2;
                c.T = j3;
                c.S = j4;
                B(k5Var.a).q0(c);
            }
        }
    }

    public static void R(final int i, final long j, final long j2, final long j3, final k5 k5Var, final gx1 gx1Var, final vh7 vh7Var, final vh7 vh7Var2, final hna hnaVar, final HashMap hashMap, final TLRPC.BotInlineResult botInlineResult, final TL_stories.StoryItem storyItem, final e eVar, final boolean z) {
        upa d;
        TLRPC.TL_webPagePending tL_webPagePending;
        if (botInlineResult != null) {
            TLRPC.BotInlineMessage botInlineMessage = botInlineResult.send_message;
            if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaAuto) {
                new Thread(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.voa.run():void");
                    }
                }).run();
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageText) {
                if (dm3.B(j)) {
                    for (int i2 = 0; i2 < botInlineResult.send_message.entities.size(); i2++) {
                        TLRPC.MessageEntity messageEntity = botInlineResult.send_message.entities.get(i2);
                        if (messageEntity instanceof TLRPC.TL_messageEntityUrl) {
                            tL_webPagePending = new TLRPC.TL_webPagePending();
                            String str = botInlineResult.send_message.message;
                            int i3 = messageEntity.offset;
                            tL_webPagePending.url = str.substring(i3, messageEntity.length + i3);
                            break;
                        }
                    }
                }
                tL_webPagePending = null;
                TLRPC.TL_webPagePending tL_webPagePending2 = tL_webPagePending;
                TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult.send_message;
                upa b = upa.b(botInlineMessage2.message, j, vh7Var, vh7Var2, tL_webPagePending2, !botInlineMessage2.no_webpage, botInlineMessage2.entities, botInlineMessage2.reply_markup, hashMap, z, i, 0, null, false);
                b.K = hnaVar;
                b.J = gx1Var;
                b.S = j2;
                b.T = j3;
                B(k5Var.a).q0(b);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageRichMessage) {
                r7c r7cVar = botInlineMessage.rich_message;
                upa c = upa.c(null, null, null, null, null, null, null, null, null, null, j, null, vh7Var, vh7Var2, null, true, null, null, botInlineMessage.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                c.a0 = r7cVar;
                c.K = hnaVar;
                c.J = gx1Var;
                c.S = j2;
                c.T = j3;
                B(k5Var.a).q0(c);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageWidget) {
                TLRPC.TL_botInlineMessageWidget tL_botInlineMessageWidget = (TLRPC.TL_botInlineMessageWidget) botInlineMessage;
                TLRPC.TL_messageMediaWidget tL_messageMediaWidget = new TLRPC.TL_messageMediaWidget();
                tL_messageMediaWidget.width = tL_botInlineMessageWidget.width;
                tL_messageMediaWidget.height = tL_botInlineMessageWidget.height;
                tL_messageMediaWidget.payload = tL_botInlineMessageWidget.payload;
                tL_messageMediaWidget.public_data = tL_botInlineMessageWidget.public_data;
                tL_messageMediaWidget.public_data_hash = tL_botInlineMessageWidget.public_data_hash;
                tL_messageMediaWidget.chat_data = tL_botInlineMessageWidget.chat_data;
                tL_messageMediaWidget.widget_id = tL_botInlineMessageWidget.widget_id;
                upa d2 = upa.d(tL_messageMediaWidget, j, vh7Var, vh7Var2, botInlineResult.send_message.reply_markup, hashMap, z, i);
                d2.b = tL_botInlineMessageWidget.message;
                d2.w = tL_botInlineMessageWidget.entities;
                d2.L = tL_botInlineMessageWidget.invert_media;
                d2.K = hnaVar;
                d2.J = gx1Var;
                d2.S = j2;
                d2.T = j3;
                B(k5Var.a).q0(d2);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                TLRPC.BotInlineMessage botInlineMessage3 = botInlineResult.send_message;
                tL_messageMediaVenue.geo = botInlineMessage3.geo;
                tL_messageMediaVenue.address = botInlineMessage3.address;
                tL_messageMediaVenue.title = botInlineMessage3.title;
                tL_messageMediaVenue.provider = botInlineMessage3.provider;
                String str2 = botInlineMessage3.venue_type;
                tL_messageMediaVenue.venue_id = str2;
                tL_messageMediaVenue.venue_type = str2;
                if (str2 == null) {
                    tL_messageMediaVenue.venue_type = "";
                }
                upa d3 = upa.d(tL_messageMediaVenue, j, vh7Var, vh7Var2, botInlineMessage3.reply_markup, hashMap, z, i);
                d3.K = hnaVar;
                d3.J = gx1Var;
                d3.S = j2;
                d3.T = j3;
                B(k5Var.a).q0(d3);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo) {
                if (botInlineMessage.period == 0 && botInlineMessage.proximity_notification_radius == 0) {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.BotInlineMessage botInlineMessage4 = botInlineResult.send_message;
                    tL_messageMediaGeo.geo = botInlineMessage4.geo;
                    tL_messageMediaGeo.heading = botInlineMessage4.heading;
                    d = upa.d(tL_messageMediaGeo, j, vh7Var, vh7Var2, botInlineMessage4.reply_markup, hashMap, z, i);
                } else {
                    TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
                    TLRPC.BotInlineMessage botInlineMessage5 = botInlineResult.send_message;
                    int i4 = botInlineMessage5.period;
                    if (i4 == 0) {
                        i4 = 900;
                    }
                    tL_messageMediaGeoLive.period = i4;
                    tL_messageMediaGeoLive.geo = botInlineMessage5.geo;
                    tL_messageMediaGeoLive.heading = botInlineMessage5.heading;
                    tL_messageMediaGeoLive.proximity_notification_radius = botInlineMessage5.proximity_notification_radius;
                    d = upa.d(tL_messageMediaGeoLive, j, vh7Var, vh7Var2, botInlineMessage5.reply_markup, hashMap, z, i);
                }
                d.K = hnaVar;
                d.J = gx1Var;
                d.S = j2;
                d.T = j3;
                B(k5Var.a).q0(d);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaContact) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                TLRPC.BotInlineMessage botInlineMessage6 = botInlineResult.send_message;
                tL_user.phone = botInlineMessage6.phone_number;
                tL_user.first_name = botInlineMessage6.first_name;
                tL_user.last_name = botInlineMessage6.last_name;
                TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                restrictionReason.text = botInlineResult.send_message.vcard;
                restrictionReason.platform = "";
                restrictionReason.reason = "";
                tL_user.restriction_reason.add(restrictionReason);
                upa g = upa.g(tL_user, j, vh7Var, vh7Var2, botInlineResult.send_message.reply_markup, hashMap, z, i, 0);
                g.K = hnaVar;
                g.J = gx1Var;
                g.S = j2;
                g.T = j3;
                B(k5Var.a).q0(g);
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaInvoice) {
                if (!dm3.B(j)) {
                    TLRPC.TL_botInlineMessageMediaInvoice tL_botInlineMessageMediaInvoice = (TLRPC.TL_botInlineMessageMediaInvoice) botInlineResult.send_message;
                    TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = new TLRPC.TL_messageMediaInvoice();
                    tL_messageMediaInvoice.shipping_address_requested = tL_botInlineMessageMediaInvoice.shipping_address_requested;
                    tL_messageMediaInvoice.test = tL_botInlineMessageMediaInvoice.test;
                    tL_messageMediaInvoice.title = tL_botInlineMessageMediaInvoice.title;
                    tL_messageMediaInvoice.description = tL_botInlineMessageMediaInvoice.description;
                    TLRPC.WebDocument webDocument = tL_botInlineMessageMediaInvoice.photo;
                    if (webDocument != null) {
                        tL_messageMediaInvoice.webPhoto = webDocument;
                        tL_messageMediaInvoice.flags |= 1;
                    }
                    tL_messageMediaInvoice.currency = tL_botInlineMessageMediaInvoice.currency;
                    tL_messageMediaInvoice.total_amount = tL_botInlineMessageMediaInvoice.total_amount;
                    tL_messageMediaInvoice.start_param = "";
                    upa c2 = upa.c(null, null, null, null, null, null, null, null, null, tL_messageMediaInvoice, j, null, vh7Var, vh7Var2, null, true, null, null, botInlineResult.send_message.reply_markup, hashMap, z, i, 0, 0, null, null, false, false);
                    c2.K = hnaVar;
                    c2.J = gx1Var;
                    c2.S = j2;
                    c2.T = j3;
                    B(k5Var.a).q0(c2);
                }
            } else if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaWebPage) {
                TLRPC.TL_webPagePending tL_webPagePending3 = new TLRPC.TL_webPagePending();
                tL_webPagePending3.url = ((TLRPC.TL_botInlineMessageMediaWebPage) botInlineMessage).url;
                TLRPC.BotInlineMessage botInlineMessage7 = botInlineResult.send_message;
                upa b2 = upa.b(botInlineMessage7.message, j, vh7Var, vh7Var2, tL_webPagePending3, !botInlineMessage7.no_webpage, botInlineMessage7.entities, botInlineMessage7.reply_markup, hashMap, z, i, 0, null, false);
                b2.K = hnaVar;
                b2.J = gx1Var;
                b2.S = j2;
                b2.T = j3;
                b2.L = botInlineResult.send_message.invert_media;
                B(k5Var.a).q0(b2);
            }
        }
    }

    public static void S(k5 k5Var, String str, String str2, Uri uri, String str3, String str4, long j, vh7 vh7Var, vh7 vh7Var2, TL_stories.StoryItem storyItem, gx1 gx1Var, boolean z, hk3 hk3Var, hna hnaVar) {
        ArrayList arrayList;
        if ((str == null || str2 == null) && uri == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (uri != null) {
            arrayList = new ArrayList();
            arrayList.add(uri);
        } else {
            arrayList = null;
        }
        ArrayList arrayList4 = arrayList;
        if (str != null) {
            arrayList2.add(str);
            arrayList3.add(str2);
        }
        U(0, j, 0L, 0L, 0L, k5Var, gx1Var, hk3Var, vh7Var, vh7Var2, null, null, null, hnaVar, str3, str4, arrayList2, arrayList3, arrayList4, null, null, null, storyItem, z, false);
    }

    public static int T(defpackage.k5 r40, java.lang.String r41, java.lang.String r42, android.net.Uri r43, java.lang.String r44, final long r45, final defpackage.vh7 r47, final defpackage.vh7 r48, final org.telegram.tgnet.tl.TL_stories.StoryItem r49, final defpackage.gx1 r50, final java.util.ArrayList r51, final defpackage.vh7 r52, long[] r53, boolean r54, java.lang.CharSequence r55, final boolean r56, int r57, java.lang.Integer[] r58, boolean r59, final defpackage.hna r60, final long r61, final boolean r63, final long r64, final long r66, final defpackage.kk7 r68, final defpackage.gz8 r69, final int r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.T(k5, java.lang.String, java.lang.String, android.net.Uri, java.lang.String, long, vh7, vh7, org.telegram.tgnet.tl.TL_stories$StoryItem, gx1, java.util.ArrayList, vh7, long[], boolean, java.lang.CharSequence, boolean, int, java.lang.Integer[], boolean, hna, long, boolean, long, long, kk7, gz8, int):int");
    }

    public static void U(final int i, final long j, final long j2, final long j3, final long j4, final k5 k5Var, final gx1 gx1Var, final hk3 hk3Var, final vh7 vh7Var, final vh7 vh7Var2, final vh7 vh7Var3, final kk7 kk7Var, final gz8 gz8Var, final hna hnaVar, final String str, final String str2, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ArrayList arrayList4, final ArrayList arrayList5, final ArrayList arrayList6, final TL_stories.StoryItem storyItem, final boolean z, final boolean z2) {
        if (arrayList == null && arrayList2 == null && arrayList3 == null) {
            return;
        }
        if (arrayList == null || arrayList2 == null || arrayList.size() == arrayList2.size()) {
            Utilities.e.b(new Runnable() {
                @Override
                public final void run() {
                    int i2;
                    boolean z3;
                    String str3;
                    ArrayList arrayList7;
                    String str4;
                    long j5;
                    boolean z4;
                    boolean z5;
                    int i3;
                    k5 k5Var2;
                    Uri uri;
                    long j6;
                    int i4;
                    String str5;
                    kk7 kk7Var2;
                    long j7;
                    int i5;
                    ArrayList arrayList8;
                    boolean z6;
                    ArrayList arrayList9;
                    boolean z7;
                    int i6;
                    long[] jArr = new long[1];
                    Integer[] numArr = new Integer[1];
                    long j8 = j;
                    boolean B = dm3.B(j8);
                    ArrayList arrayList10 = arrayList;
                    String str6 = str;
                    gz8 gz8Var2 = gz8Var;
                    k5 k5Var3 = k5Var;
                    int i7 = i;
                    String str7 = str2;
                    vh7 vh7Var4 = vh7Var;
                    vh7 vh7Var5 = vh7Var2;
                    TL_stories.StoryItem storyItem2 = storyItem;
                    String str8 = str7;
                    gx1 gx1Var2 = gx1Var;
                    ArrayList arrayList11 = arrayList4;
                    vh7 vh7Var6 = vh7Var3;
                    boolean z8 = z;
                    hk3 hk3Var2 = hk3Var;
                    hna hnaVar2 = hnaVar;
                    hk3 hk3Var3 = hk3Var2;
                    int i8 = i7;
                    long j9 = j2;
                    boolean z9 = z2;
                    String str9 = str6;
                    long j10 = j9;
                    long j11 = j3;
                    long j12 = j4;
                    kk7 kk7Var3 = kk7Var;
                    if (arrayList10 != null) {
                        int size = arrayList10.size();
                        int i9 = 0;
                        i2 = 0;
                        int i10 = 0;
                        z3 = true;
                        while (i9 < size) {
                            hk3 hk3Var4 = hk3Var3;
                            if (i9 == 0) {
                                str5 = str9;
                            } else {
                                str5 = null;
                            }
                            boolean z10 = z9;
                            if (!B && size > 1 && i10 % 10 == 0 && gz8Var2 == null) {
                                kk7Var2 = kk7Var3;
                                j7 = j8;
                                long j13 = jArr[0];
                                if (j13 != 0) {
                                    i5 = i8;
                                    wpa.y(k5Var3, j13, i5);
                                } else {
                                    i5 = i8;
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i10 = 0;
                            } else {
                                kk7Var2 = kk7Var3;
                                j7 = j8;
                                i5 = i8;
                            }
                            int i11 = i10 + 1;
                            long j14 = jArr[0];
                            if ((gz8Var2 == null && i11 == 10) || i9 == size - 1) {
                                arrayList8 = arrayList11;
                                z6 = true;
                            } else {
                                arrayList8 = arrayList11;
                                z6 = false;
                            }
                            String str10 = (String) arrayList10.get(i9);
                            kk7 kk7Var4 = kk7Var2;
                            String str11 = (String) arrayList2.get(i9);
                            int i12 = i11;
                            String str12 = str8;
                            if (i9 == 0) {
                                arrayList9 = arrayList8;
                            } else {
                                arrayList9 = null;
                            }
                            String str13 = str9;
                            if (hk3Var4 == null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            long j15 = j10;
                            if (!z3) {
                                j10 = 0;
                            }
                            ArrayList arrayList12 = arrayList5;
                            if (arrayList12 != null) {
                                i6 = ((Integer) arrayList12.get(i9)).intValue();
                            } else {
                                i6 = -1;
                            }
                            int i13 = i9;
                            int i14 = size;
                            long j16 = j7;
                            ArrayList arrayList13 = arrayList10;
                            ArrayList arrayList14 = arrayList8;
                            int i15 = i5;
                            j8 = j16;
                            i2 = wpa.T(k5Var3, str10, str11, null, str12, j8, vh7Var4, vh7Var5, storyItem2, gx1Var2, arrayList9, vh7Var6, jArr, z6, str5, z8, i15, numArr, z7, hnaVar2, j10, z10, j11, j12, kk7Var4, gz8Var2, i6);
                            k5 k5Var4 = k5Var3;
                            long j17 = jArr[0];
                            i12 = (j14 != j17 || j17 == -1) ? 1 : 1;
                            if (i2 != 0 && z6 && gz8Var2 == null && j17 != 0) {
                                wpa.y(k5Var4, j17, i15);
                                jArr[0] = 0;
                                i12 = 0;
                            }
                            int i16 = i13 + 1;
                            i8 = i15;
                            k5Var3 = k5Var4;
                            str8 = str12;
                            kk7Var3 = kk7Var4;
                            z3 = false;
                            arrayList10 = arrayList13;
                            arrayList11 = arrayList14;
                            str9 = str13;
                            j10 = j15;
                            hk3Var3 = hk3Var4;
                            i9 = i16;
                            z9 = z10;
                            size = i14;
                            i10 = i12;
                        }
                    } else {
                        i2 = 0;
                        z3 = true;
                    }
                    boolean z11 = z9;
                    k5 k5Var5 = k5Var3;
                    ArrayList arrayList15 = arrayList10;
                    kk7 kk7Var5 = kk7Var3;
                    String str14 = str8;
                    ArrayList arrayList16 = arrayList11;
                    hk3 hk3Var5 = hk3Var3;
                    int i17 = i8;
                    String str15 = str9;
                    long j18 = j10;
                    ArrayList arrayList17 = arrayList3;
                    if (arrayList17 != null) {
                        jArr[0] = 0;
                        int size2 = arrayList17.size();
                        boolean z12 = z11;
                        int i18 = 0;
                        int i19 = 0;
                        while (i18 < arrayList17.size()) {
                            if (i18 == 0 && (arrayList15 == null || arrayList15.size() == 0)) {
                                str3 = str15;
                            } else {
                                str3 = null;
                            }
                            if (i18 == 0 && (arrayList15 == null || arrayList15.size() == 0)) {
                                arrayList7 = arrayList16;
                            } else {
                                arrayList7 = null;
                            }
                            ArrayList arrayList18 = arrayList7;
                            if (!B && size2 > 1 && i19 % 10 == 0 && gz8Var2 == null) {
                                str4 = str14;
                                j5 = j8;
                                long j19 = jArr[0];
                                if (j19 != 0) {
                                    wpa.y(k5Var5, j19, i17);
                                }
                                jArr[0] = Utilities.b.nextLong();
                                i19 = 0;
                            } else {
                                str4 = str14;
                                j5 = j8;
                            }
                            int i20 = i19 + 1;
                            long j20 = jArr[0];
                            if ((gz8Var2 == null && i20 == 10) || i18 == size2 - 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            Uri uri2 = (Uri) arrayList17.get(i18);
                            if (hk3Var5 == null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z3) {
                                i3 = size2;
                                k5Var2 = k5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = j18;
                            } else {
                                i3 = size2;
                                k5Var2 = k5Var5;
                                uri = uri2;
                                j8 = j5;
                                j6 = 0;
                            }
                            ArrayList arrayList19 = arrayList17;
                            ArrayList arrayList20 = arrayList6;
                            if (arrayList20 != null) {
                                i4 = ((Integer) arrayList20.get(i18)).intValue();
                            } else {
                                i4 = -1;
                            }
                            int i21 = i18;
                            int i22 = i17;
                            int i23 = i20;
                            str14 = str4;
                            boolean z13 = z12;
                            int i24 = i3;
                            i2 = wpa.T(k5Var2, null, null, uri, str14, j8, vh7Var4, vh7Var5, storyItem2, gx1Var2, arrayList18, vh7Var6, jArr, z4, str3, z8, i22, numArr, z5, hnaVar2, j6, z13, j11, j12, kk7Var5, gz8Var2, i4);
                            i17 = i22;
                            long j21 = jArr[0];
                            if (j20 != j21 || j21 == -1) {
                                i23 = 1;
                            }
                            if (i2 != 0 && z4 && gz8Var2 == null && j21 != 0) {
                                wpa.y(k5Var2, j21, i17);
                                jArr[0] = 0;
                                i19 = 0;
                            } else {
                                i19 = i23;
                            }
                            i18 = i21 + 1;
                            k5Var5 = k5Var2;
                            z12 = z13;
                            z3 = false;
                            size2 = i24;
                            arrayList17 = arrayList19;
                        }
                    }
                    k5 k5Var6 = k5Var5;
                    int i25 = i2;
                    if (hk3Var5 != null) {
                        ((o26) hk3Var5.b).h();
                    }
                    if (i25 != 0) {
                        an.h3(new xr7(i25, k5Var6, (byte) 20));
                    }
                }
            });
        }
    }

    public static void V(k5 k5Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CharSequence charSequence, String str, long j, vh7 vh7Var, vh7 vh7Var2, boolean z, int i) {
        k5 k5Var2;
        CharSequence charSequence2;
        ArrayList arrayList4;
        String str2 = null;
        if (charSequence != null) {
            CharSequence[] charSequenceArr = {charSequence};
            k5Var2 = k5Var;
            ArrayList Z = q57.e0(k5Var2.a).Z(charSequenceArr, true, true);
            charSequence2 = charSequenceArr[0];
            arrayList4 = Z;
        } else {
            k5Var2 = k5Var;
            charSequence2 = charSequence;
            arrayList4 = null;
        }
        if (charSequence2 != null) {
            str2 = charSequence2.toString();
        }
        U(i, j, 0L, 0L, 0L, k5Var2, null, null, vh7Var, vh7Var2, null, null, null, null, str2, str, arrayList, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
    }

    public static void W(final k5 k5Var, final ArrayList arrayList, final long j, final vh7 vh7Var, final vh7 vh7Var2, final TL_stories.StoryItem storyItem, final gx1 gx1Var, final boolean z, boolean z2, final vh7 vh7Var3, final TLRPC.TL_inputPollAnswer tL_inputPollAnswer, final boolean z3, final int i, final int i2, final boolean z4, final hk3 hk3Var, final hna hnaVar, final long j2, final boolean z5, final long j3, final long j4, final kk7 kk7Var, final gz8 gz8Var, final boolean z6) {
        final boolean z7;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z7 = z2;
                break;
            } else if (((vpa) arrayList.get(i3)).h > 0) {
                z7 = false;
                break;
            } else {
                i3++;
            }
        }
        final long j5 = gz8Var != null ? gz8Var.c : 0L;
        final boolean z8 = j5 != 0;
        M.b(new Runnable() {
            @Override
            public final void run() {
                wpa.J(arrayList, j, z, z7, z8, k5Var, j5, vh7Var3, tL_inputPollAnswer, vh7Var, vh7Var2, z3, i, i2, storyItem, gx1Var, hnaVar, j2, z5, j3, j4, kk7Var, gz8Var, z6, hk3Var, z4);
            }
        });
    }

    public static void X(k5 k5Var, Uri uri, long j, vh7 vh7Var, vh7 vh7Var2, hk3 hk3Var, vh7 vh7Var3, boolean z, int i, hna hnaVar) {
        Y(k5Var, null, null, uri, j, vh7Var, vh7Var2, null, null, null, hk3Var, 0, vh7Var3, null, z, i, false, null, hnaVar, 0L, 0L, 0L, null);
    }

    public static void Y(k5 k5Var, String str, String str2, Uri uri, long j, vh7 vh7Var, vh7 vh7Var2, gx1 gx1Var, ArrayList arrayList, ArrayList arrayList2, hk3 hk3Var, int i, vh7 vh7Var3, sje sjeVar, boolean z, int i2, boolean z2, CharSequence charSequence, hna hnaVar, long j2, long j3, long j4, kk7 kk7Var) {
        ?? obj = new Object();
        obj.c = str;
        obj.e = str2;
        obj.a = uri;
        if (charSequence != null) {
            obj.d = charSequence.toString();
        }
        obj.i = arrayList;
        obj.h = i;
        if (arrayList2 != null) {
            obj.j = new ArrayList(arrayList2);
        }
        obj.k = sjeVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(obj);
        W(k5Var, arrayList3, j, vh7Var, vh7Var2, null, gx1Var, z2, false, vh7Var3, null, z, i2, 0, false, hk3Var, hnaVar, j2, false, j3, j4, kk7Var, null, false);
    }

    public static void Z(k5 k5Var, CharSequence charSequence, long j, long j2, boolean z, int i, int i2) {
        at7.b0(k5Var.a).a.b(new mna(charSequence, k5Var, j2, j, z, i, i2, (byte) 1));
    }

    public static void a0(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, gx1 gx1Var, vh7 vh7Var, vh7 vh7Var2, vh7 vh7Var3, kk7 kk7Var, hna hnaVar, sje sjeVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        if (str != null && str.length() != 0) {
            new Thread(new moa(i, i2, j, j2, j3, j4, k5Var, gx1Var, vh7Var3, vh7Var, vh7Var2, kk7Var, hnaVar, sjeVar, charSequence, str, str2, arrayList, photo, storyItem, z3, z, z2)).start();
        }
    }

    public static boolean h(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            for (ao aoVar : (ao[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ao.class)) {
                if (aoVar.fromEmojiKeyboard) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void i(TL_iv.RichText richText) {
        if (richText != null) {
            richText.parentRichText = null;
            TL_iv.RichText richText2 = richText.text;
            if (richText2 != null) {
                i(richText2);
            }
            ArrayList<TL_iv.RichText> arrayList = richText.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_iv.RichText richText3 = arrayList.get(i);
                    i++;
                    i(richText3);
                }
            }
        }
    }

    public static void j(TL_iv.PageBlock pageBlock, IdentityHashMap identityHashMap) {
        Field[] fields;
        Field[] fields2;
        if (pageBlock != null && identityHashMap.put(pageBlock, Boolean.TRUE) == null) {
            for (Field field : pageBlock.getClass().getFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(pageBlock);
                        if (obj instanceof TL_iv.RichText) {
                            i((TL_iv.RichText) obj);
                        } else if (obj instanceof TL_iv.PageBlock) {
                            j((TL_iv.PageBlock) obj, identityHashMap);
                        } else if (obj instanceof k6c) {
                            i(((k6c) obj).text);
                            i(((k6c) obj).credit);
                        } else if (obj instanceof List) {
                            for (Object obj2 : (List) obj) {
                                if (obj2 instanceof TL_iv.PageBlock) {
                                    j((TL_iv.PageBlock) obj2, identityHashMap);
                                } else if (obj2 instanceof TL_iv.RichText) {
                                    i((TL_iv.RichText) obj2);
                                } else if ((obj2 instanceof TL_iv.PageListItem) || (obj2 instanceof TL_iv.PageListOrderedItem)) {
                                    for (Field field2 : obj2.getClass().getFields()) {
                                        if (!Modifier.isStatic(field2.getModifiers())) {
                                            try {
                                                Object obj3 = field2.get(obj2);
                                                if (obj3 instanceof TL_iv.RichText) {
                                                    i((TL_iv.RichText) obj3);
                                                } else if (obj3 instanceof List) {
                                                    for (Object obj4 : (List) obj3) {
                                                        if (obj4 instanceof TL_iv.PageBlock) {
                                                            j((TL_iv.PageBlock) obj4, identityHashMap);
                                                        }
                                                    }
                                                }
                                            } catch (IllegalAccessException unused) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (IllegalAccessException unused2) {
                    }
                }
            }
        }
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) arrayList.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                    tL_documentAttributeVideo_layer159.flags = documentAttribute.flags;
                    tL_documentAttributeVideo_layer159.round_message = documentAttribute.round_message;
                    tL_documentAttributeVideo_layer159.supports_streaming = documentAttribute.supports_streaming;
                    tL_documentAttributeVideo_layer159.duration = documentAttribute.duration;
                    tL_documentAttributeVideo_layer159.w = documentAttribute.w;
                    tL_documentAttributeVideo_layer159.h = documentAttribute.h;
                    arrayList2.add(tL_documentAttributeVideo_layer159);
                } else {
                    arrayList2.add(documentAttribute);
                }
            }
        }
        return arrayList2;
    }

    public static TL_iv.TL_inputRichMessage l0(r7c r7cVar, ArrayList arrayList) {
        TL_iv.TL_inputRichMessage tL_inputRichMessage = new TL_iv.TL_inputRichMessage();
        if (r7cVar != null) {
            tL_inputRichMessage.rtl = r7cVar.rtl;
            tL_inputRichMessage.blocks = new ArrayList<>(r7cVar.blocks.size());
            for (int i = 0; i < r7cVar.blocks.size(); i++) {
                tL_inputRichMessage.blocks.add(x0(r7cVar.blocks.get(i)));
            }
            ArrayList<TLRPC.Photo> arrayList2 = r7cVar.photos;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputRichMessage.flags |= 4;
                ArrayList<TLRPC.Photo> arrayList3 = r7cVar.photos;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    TLRPC.Photo photo = arrayList3.get(i2);
                    i2++;
                    TLRPC.Photo photo2 = photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo2.id;
                    tL_inputPhoto.access_hash = photo2.access_hash;
                    byte[] bArr = photo2.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    tL_inputPhoto.file_reference = bArr;
                    tL_inputRichMessage.photos.add(tL_inputPhoto);
                }
            }
            ArrayList<TLRPC.Document> arrayList4 = r7cVar.documents;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                tL_inputRichMessage.flags |= 8;
                ArrayList<TLRPC.Document> arrayList5 = r7cVar.documents;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document = arrayList5.get(i3);
                    i3++;
                    TLRPC.Document document2 = document;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.access_hash = document2.access_hash;
                    byte[] bArr2 = document2.file_reference;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    tL_inputDocument.file_reference = bArr2;
                    tL_inputRichMessage.documents.add(tL_inputDocument);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputRichMessage.flags |= 16;
                tL_inputRichMessage.users.addAll(arrayList);
            }
        }
        return tL_inputRichMessage;
    }

    public static void m(long j, long j2, File file, File file2) {
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            FileChannel channel2 = new FileOutputStream(file2).getChannel();
            channel.position(j);
            ByteBuffer allocate = ByteBuffer.allocate(262144);
            while (j2 > 0) {
                allocate.clear();
                allocate.limit((int) Math.min(allocate.capacity(), j2));
                int read = channel.read(allocate);
                if (read <= 0) {
                    break;
                }
                allocate.flip();
                channel2.write(allocate);
                j2 -= read;
            }
            channel2.force(true);
            channel2.close();
            channel.close();
        } catch (Throwable th) {
            if (channel != null) {
                try {
                    channel.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static sje n(long j, String str) {
        int i;
        int i2;
        long c;
        float f;
        int[] iArr = new int[11];
        AnimatedFileNative.d(str, iArr, j);
        if (iArr[0] == 0) {
            if (a41.a) {
                mk4.b("video hasn't avc1 atom");
                return null;
            }
            return null;
        }
        long length = new File(str).length();
        int B = MediaController.B(str);
        if (B == -1) {
            B = iArr[3];
        }
        float f2 = iArr[4];
        long j2 = iArr[5];
        int i3 = iArr[7];
        sje sjeVar = new sje();
        sjeVar.a = -1L;
        sjeVar.b = -1L;
        sjeVar.m = B;
        sjeVar.o = str;
        sjeVar.p = j;
        sjeVar.n = i3;
        sjeVar.r = (long) Math.ceil(f2);
        boolean z = true;
        int i4 = iArr[1];
        sjeVar.h = i4;
        sjeVar.k = i4;
        int i5 = iArr[2];
        sjeVar.i = i5;
        sjeVar.l = i5;
        sjeVar.g = iArr[8];
        sjeVar.w = f2 * 1000.0f;
        float max = Math.max(i4, i5);
        float f3 = 1280.0f;
        if (max > 1280.0f) {
            i = 4;
        } else if (max > 854.0f) {
            i = 3;
        } else if (max > 640.0f) {
            i = 2;
        } else {
            i = 1;
        }
        cx3 q = cx3.q(mfe.w0);
        int e = a.e();
        if (e == 1) {
            i2 = q.p().h;
        } else if (e == 2) {
            i2 = q.o().h;
        } else {
            i2 = q.n().h;
        }
        int round = Math.round(i2 / (100.0f / i));
        if (round > i) {
            round = i;
        }
        if (new File(str).length() < 1048576000) {
            if (round == i && Math.max(sjeVar.h, sjeVar.i) <= 1280) {
                z = false;
            } else {
                if (round != 1) {
                    if (round != 2) {
                        if (round == 3) {
                            f3 = 848.0f;
                        }
                    } else {
                        f3 = 640.0f;
                    }
                } else {
                    f3 = 432.0f;
                }
                int i6 = sjeVar.h;
                int i7 = sjeVar.i;
                if (i6 > i7) {
                    f = i6;
                } else {
                    f = i7;
                }
                float f4 = f3 / f;
                sjeVar.k = Math.round((i6 * f4) / 2.0f) << 1;
                sjeVar.l = Math.round((sjeVar.i * f4) / 2.0f) << 1;
            }
            B = MediaController.O(sjeVar.i, sjeVar.h, B, sjeVar.l, sjeVar.k);
        } else {
            z = false;
        }
        if (!z) {
            sjeVar.k = sjeVar.h;
            sjeVar.l = sjeVar.i;
            sjeVar.m = B;
            sjeVar.q = length;
            c = length;
        } else {
            sjeVar.m = B;
            c = qz6.c(f2 / 1000.0f, MediaController.q(sjeVar.k, sjeVar.l, B, false), 8.0f, (float) j2);
            sjeVar.q = c;
        }
        if (c == 0) {
            sjeVar.q = 1L;
        }
        return sjeVar;
    }

    public static Bitmap q(int i, String str) {
        float f;
        if (i == 2) {
            f = 1920.0f;
        } else if (i == 3) {
            f = 96.0f;
        } else {
            f = 512.0f;
        }
        Bitmap r = r(str, 0L, null, false);
        if (r != null) {
            int width = r.getWidth();
            int height = r.getHeight();
            float f2 = width;
            if (f2 > f || height > f) {
                float max = Math.max(width, height) / f;
                return Bitmap.createScaledBitmap(r, (int) (f2 / max), (int) (height / max), true);
            }
        }
        return r;
    }

    public static Bitmap r(String str, long j, int[] iArr, boolean z) {
        if (z) {
            fo foVar = new fo(new File(str), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
            Bitmap q = foVar.q(j, z);
            if (iArr != null) {
                iArr[0] = foVar.d[2];
            }
            foVar.u();
            if (q == null) {
                return r(str, j, iArr, false);
            }
            return q;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        Bitmap bitmap = null;
        try {
            mediaMetadataRetriever.setDataSource(str);
            bitmap = mediaMetadataRetriever.getFrameAtTime(j, 1);
            if (bitmap == null) {
                bitmap = mediaMetadataRetriever.getFrameAtTime(j, 3);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused2) {
            }
            throw th;
        }
        try {
            mediaMetadataRetriever.release();
        } catch (Throwable unused3) {
        }
        return bitmap;
    }

    public static void v(k5 k5Var, boolean z, TLObject tLObject, String str, Uri uri, long j, boolean z2) {
        int i;
        boolean z3;
        TLRPC.PhotoSize X;
        TLRPC.PhotoSize X2;
        if (tLObject instanceof TLRPC.TL_photo) {
            TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) tLObject;
            TLRPC.PhotoSize y = hk4.y(tL_photo.sizes, 90, false, null, false);
            if (!(y instanceof TLRPC.TL_photoStrippedSize) && !(y instanceof TLRPC.TL_photoPathSize)) {
                hk4.I(k5Var.a);
                z3 = hk4.M(y, null, true, true).exists();
            } else {
                z3 = true;
            }
            TLRPC.PhotoSize y2 = hk4.y(tL_photo.sizes, an.b1(z2), false, null, false);
            hk4.I(k5Var.a);
            boolean exists = hk4.M(y2, null, false, true).exists();
            if (!z3 || !exists) {
                Bitmap H = nz5.H(str, uri, an.b1(false), an.b1(false), true);
                if (H == null) {
                    H = nz5.H(str, uri, 800.0f, 800.0f, true);
                }
                Bitmap bitmap = H;
                if (!exists && (X2 = nz5.X(y2, bitmap, Bitmap.CompressFormat.JPEG, an.b1(false), an.b1(false), 80, false, 101, 101, false)) != y2) {
                    tL_photo.sizes.add(0, X2);
                }
                if (!z3 && (X = nz5.X(y, bitmap, Bitmap.CompressFormat.JPEG, 90.0f, 90.0f, 55, true, 0, 0, false)) != y) {
                    tL_photo.sizes.add(0, X);
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        } else if (tLObject instanceof TLRPC.TL_document) {
            TLRPC.TL_document tL_document = (TLRPC.TL_document) tLObject;
            if ((vh7.W4(tL_document) || vh7.Y3(tL_document)) && vh7.i3(tL_document)) {
                int i2 = 320;
                TLRPC.PhotoSize y3 = hk4.y(tL_document.thumbs, 320, false, null, false);
                if (!(y3 instanceof TLRPC.TL_photoStrippedSize) && !(y3 instanceof TLRPC.TL_photoPathSize)) {
                    hk4.I(k5Var.a);
                    if (!hk4.M(y3, null, true, true).exists()) {
                        Bitmap r = r(str, j, null, false);
                        if (r == null) {
                            r = q(1, str);
                        }
                        Bitmap bitmap2 = r;
                        if (z) {
                            i2 = 90;
                        }
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_document.thumbs;
                        float f = i2;
                        if (i2 > 90) {
                            i = 80;
                        } else {
                            i = 55;
                        }
                        int i3 = i;
                        ThreadLocal threadLocal = nz5.I;
                        arrayList.set(0, nz5.X(y3, bitmap2, Bitmap.CompressFormat.JPEG, f, f, i3, false, 0, 0, true));
                    }
                }
            }
        }
    }

    public static void w(String str, TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo, sje sjeVar) {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            mediaMetadataRetriever.setDataSource(str);
            String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
            if (extractMetadata != null) {
                tL_documentAttributeVideo.w = Integer.parseInt(extractMetadata);
            }
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            if (extractMetadata2 != null) {
                tL_documentAttributeVideo.h = Integer.parseInt(extractMetadata2);
            }
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
            if (extractMetadata3 != null) {
                tL_documentAttributeVideo.duration = Long.parseLong(extractMetadata3) / 1000.0d;
            }
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
            if (extractMetadata4 != null) {
                int intValue = Utilities.z(extractMetadata4).intValue();
                if (sjeVar == null && (intValue == 90 || intValue == 270)) {
                    int i = tL_documentAttributeVideo.w;
                    tL_documentAttributeVideo.w = tL_documentAttributeVideo.h;
                    tL_documentAttributeVideo.h = i;
                }
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            mk4.g(e, true);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
            }
            try {
                MediaPlayer create = MediaPlayer.create(a.b, Uri.fromFile(new File(str)));
                if (create != null) {
                    tL_documentAttributeVideo.duration = create.getDuration() / 1000.0d;
                    tL_documentAttributeVideo.w = create.getVideoWidth();
                    tL_documentAttributeVideo.h = create.getVideoHeight();
                    create.release();
                }
            } catch (Exception e5) {
                mk4.g(e5, true);
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception e6) {
                    mk4.g(e6, true);
                }
            }
            throw th;
        }
    }

    public static boolean w0(Uri uri, String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (str != null) {
            try {
                BitmapFactory.decodeFile(str, options);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } else {
            try {
                InputStream openInputStream = a.b.getContentResolver().openInputStream(uri);
                BitmapFactory.decodeStream(openInputStream, null, options);
                if (openInputStream != null) {
                    openInputStream.close();
                }
            } catch (Exception unused) {
            }
        }
        if (options.outWidth < 800 && options.outHeight < 800) {
            return true;
        }
        return false;
    }

    public static TL_iv.PageBlock x0(TL_iv.PageBlock pageBlock) {
        TLRPC.InputGeoPoint inputGeoPoint;
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
            TL_iv.inputPageBlockMap inputpageblockmap = new TL_iv.inputPageBlockMap();
            TLRPC.GeoPoint geoPoint = pageblockmap.geo;
            if (!(geoPoint instanceof TLRPC.TL_geoPoint)) {
                inputGeoPoint = new TLRPC.TL_inputGeoPointEmpty();
            } else {
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                tL_inputGeoPoint.lat = geoPoint.lat;
                tL_inputGeoPoint._long = geoPoint._long;
                int i = geoPoint.accuracy_radius;
                if (i != 0) {
                    tL_inputGeoPoint.flags |= 1;
                    tL_inputGeoPoint.accuracy_radius = i;
                }
                inputGeoPoint = tL_inputGeoPoint;
            }
            inputpageblockmap.geo = inputGeoPoint;
            inputpageblockmap.zoom = pageblockmap.zoom;
            inputpageblockmap.w = pageblockmap.w;
            inputpageblockmap.h = pageblockmap.h;
            inputpageblockmap.caption = pageblockmap.caption;
            return inputpageblockmap;
        }
        return pageBlock;
    }

    public static void y(k5 k5Var, long j, int i) {
        an.h3(new b12(k5Var, j, i, (byte) 5));
    }

    public final npa A(long j) {
        return (npa) this.H.f(j);
    }

    public final Boolean E(vh7 vh7Var, q9c q9cVar) {
        return (Boolean) this.L.get(Integer.valueOf(Objects.hash(Long.valueOf(vh7.E0(vh7Var.k)), Integer.valueOf(vh7Var.i1()), Integer.valueOf(q9cVar.id))));
    }

    public final long H(long j) {
        return ((Long) this.x.g(j, 0L)).longValue();
    }

    public final boolean I(int i) {
        if (this.c.indexOfKey(i) < 0 && this.d.indexOfKey(i) < 0) {
            return false;
        }
        return true;
    }

    public final void K(ipa ipaVar) {
        L(ipaVar, -1);
    }

    public final void L(ipa ipaVar, int i) {
        boolean z;
        int i2;
        TLObject tLObject;
        boolean z2;
        TLRPC.InputFile inputFile;
        String str;
        TLRPC.InputMedia inputMedia;
        TLRPC.InputPeer inputPeer;
        TLRPC.InputMedia inputMedia2;
        vh7 vh7Var;
        TLRPC.PhotoSize photoSize;
        ArrayList arrayList;
        TLRPC.Document document;
        TLRPC.MessageExtendedMedia messageExtendedMedia;
        TLRPC.MessageMedia messageMedia;
        TLRPC.InputMedia inputMedia3;
        TLRPC.PhotoSize photoSize2;
        int i3;
        TLRPC.InputMedia inputMedia4;
        TLRPC.InputPeer inputPeer2;
        String str2;
        sje sjeVar;
        TLRPC.InputMedia d;
        TLRPC.InputMedia inputMedia5;
        String str3;
        TLRPC.PhotoSize photoSize3;
        wpa wpaVar = this;
        ipa ipaVar2 = ipaVar;
        byte b = ipaVar2.e;
        boolean z3 = false;
        boolean z4 = true;
        if (b == 0) {
            String str4 = ipaVar2.l;
            if (str4 != null) {
                wpaVar.d0(str4, ipaVar2);
                nz5.z().I(wpaVar.currentAccount, ipaVar2.l, "file");
                return;
            }
            TLMethod tLMethod = ipaVar2.c;
            int i4 = wpaVar.currentAccount;
            if (tLMethod != null) {
                hk4.I(i4);
                String file = hk4.L(ipaVar2.g).toString();
                wpaVar.d0(file, ipaVar2);
                wpaVar.getFileLoader().k0(false, 16777216, file, true);
                wpaVar.g0(ipaVar2.m);
                return;
            }
            hk4.I(i4);
            String file2 = hk4.L(ipaVar2.g).toString();
            if (ipaVar2.d != null && (photoSize3 = ipaVar2.g) != null && photoSize3.location.dc_id != 0) {
                File file3 = new File(file2);
                if (!file3.exists()) {
                    hk4.I(wpaVar.currentAccount);
                    file2 = hk4.M(ipaVar2.g, null, true, true).toString();
                    file3 = new File(file2);
                }
                if (!file3.exists()) {
                    wpaVar.d0(hk4.t(null, ipaVar2.g), ipaVar2);
                    wpaVar.getFileLoader().Y(oz5.f(ipaVar2.g, ipaVar2.h), ipaVar2.K, "jpg", 3, 0);
                    return;
                }
            }
            wpaVar.d0(file2, ipaVar2);
            wpaVar.getFileLoader().k0(true, 16777216, file2, true);
            wpaVar.g0(ipaVar2.m);
        } else if (b == 1) {
            sje sjeVar2 = ipaVar2.o;
            if (sjeVar2 != null && sjeVar2.b() && ipaVar2.p) {
                vh7 vh7Var2 = ipaVar2.m;
                String str5 = vh7Var2.k.attachPath;
                TLRPC.Document I0 = vh7Var2.I0();
                if (str5 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(hk4.B(4));
                    sb.append("/");
                    sb.append(I0.id);
                    sb.append(".");
                    if (ipaVar2.o.O) {
                        str3 = "webm";
                    } else {
                        str3 = "mp4";
                    }
                    sb.append(str3);
                    str5 = sb.toString();
                }
                wpaVar.d0(str5, ipaVar2);
                ipaVar2.o.getClass();
                MediaController.x().e0(ipaVar2.m, false, true, false);
                wpaVar.g0(ipaVar2.m);
                return;
            }
            sje sjeVar3 = ipaVar2.o;
            if (sjeVar3 != null) {
                TLRPC.InputFile inputFile2 = sjeVar3.x;
                i3 = 4;
                if (inputFile2 != null) {
                    TLMethod tLMethod2 = ipaVar2.c;
                    if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                        inputMedia5 = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
                    } else if (tLMethod2 instanceof y1d) {
                        inputMedia5 = ((y1d) tLMethod2).media;
                    } else if (tLMethod2 instanceof m3d) {
                        inputMedia5 = ((m3d) tLMethod2).answer.input_media;
                    } else {
                        inputMedia5 = ((a5d) tLMethod2).media;
                    }
                    inputMedia5.file = inputFile2;
                    sjeVar3.x = null;
                } else if (sjeVar3.y != null) {
                    TLRPC.TL_decryptedMessage tL_decryptedMessage = (TLRPC.TL_decryptedMessage) ipaVar2.d;
                    TLRPC.DecryptedMessageMedia decryptedMessageMedia = tL_decryptedMessage.media;
                    decryptedMessageMedia.size = sjeVar3.q;
                    decryptedMessageMedia.key = sjeVar3.z;
                    decryptedMessageMedia.iv = sjeVar3.A;
                    tfa secretChatHelper = wpaVar.getSecretChatHelper();
                    vh7 vh7Var3 = ipaVar2.m;
                    secretChatHelper.j(tL_decryptedMessage, vh7Var3.k, ipaVar2.n, ipaVar2.o.y, ipaVar2.f, vh7Var3);
                    ipaVar2.o.y = null;
                    return;
                }
            } else {
                i3 = 4;
            }
            TLMethod tLMethod3 = ipaVar2.c;
            if (tLMethod3 != null) {
                if (tLMethod3 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod3;
                    inputMedia4 = tL_messages_sendMedia.media;
                    inputPeer2 = tL_messages_sendMedia.peer;
                } else if (tLMethod3 instanceof y1d) {
                    y1d y1dVar = (y1d) tLMethod3;
                    inputMedia4 = y1dVar.media;
                    inputPeer2 = y1dVar.peer;
                } else if (tLMethod3 instanceof m3d) {
                    m3d m3dVar = (m3d) tLMethod3;
                    inputMedia4 = m3dVar.answer.input_media;
                    inputPeer2 = m3dVar.peer;
                } else {
                    a5d a5dVar = (a5d) tLMethod3;
                    inputMedia4 = a5dVar.media;
                    inputPeer2 = a5dVar.peer;
                }
                if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                    TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                    if (!tL_inputMediaPaidMedia.extended_media.isEmpty()) {
                        inputMedia4 = tL_inputMediaPaidMedia.extended_media.get(0);
                    }
                }
                if ((inputMedia4 instanceof TLRPC.TL_inputMediaPoll) && (d = ey8.d((TLRPC.TL_inputMediaPoll) inputMedia4)) != null) {
                    inputMedia4 = d;
                }
                TLRPC.InputFile inputFile3 = inputMedia4.file;
                if (inputFile3 == null && !(inputMedia4 instanceof TLRPC.TL_inputMediaDocument) && ipaVar2.p) {
                    vh7 vh7Var4 = ipaVar2.m;
                    String str6 = vh7Var4.k.attachPath;
                    TLRPC.Document I02 = vh7Var4.I0();
                    TLRPC.TL_document tL_document = ipaVar2.m.E1;
                    if (tL_document != null) {
                        I02 = tL_document;
                    }
                    if (str6 == null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hk4.B(i3));
                        sb2.append("/");
                        str6 = qz6.q(sb2, I02.id, ".mp4");
                    }
                    String str7 = str6;
                    wpaVar.d0(str7, ipaVar2);
                    sje sjeVar4 = ipaVar2.m.r0;
                    if (sjeVar4 != null) {
                        if (!sjeVar4.P) {
                            if (sjeVar4.b()) {
                                wpaVar.getFileLoader().j0(str7, false, false, I02.size, 33554432, false);
                            }
                        }
                        wpaVar.g0(ipaVar2.m);
                        return;
                    }
                    wpaVar.getFileLoader().k0(false, 33554432, str7, false);
                    wpaVar.g0(ipaVar2.m);
                    return;
                }
                TLRPC.InputPhoto inputPhoto = inputMedia4.video_cover;
                if (inputPhoto == null && ipaVar2.j == null && ipaVar2.i != null && ipaVar2.q) {
                    String str8 = hk4.B(i3) + "/" + ipaVar2.i.location.volume_id + "_" + ipaVar2.i.location.local_id + ".jpg";
                    wpaVar.d0(str8, ipaVar2);
                    wpaVar.getFileLoader().k0(false, 16777216, str8, true);
                    wpaVar.g0(ipaVar2.m);
                    return;
                } else if (ipaVar2.k && (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputFile3 != null && ipaVar2.j != null) {
                    ?? tLMethod4 = new TLMethod();
                    tLMethod4.peer = inputPeer2;
                    inputMedia4.flags &= -65;
                    inputMedia4.video_cover = null;
                    tLMethod4.media = inputMedia4;
                    wpaVar.getConnectionsManager().sendRequest(tLMethod4, new lq3(wpaVar, ipaVar2, inputMedia4.spoiler, inputMedia4.ttl_seconds));
                    return;
                } else if (inputPhoto == null && ipaVar2.j != null && ipaVar2.q) {
                    ?? tLMethod5 = new TLMethod();
                    tLMethod5.peer = inputPeer2;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.file = ipaVar2.j;
                    tLMethod5.media = tL_inputMediaUploadedPhoto;
                    wpaVar.getConnectionsManager().sendRequest(tLMethod5, new koa(wpaVar, inputMedia4, ipaVar2, (byte) 1));
                    return;
                } else {
                    vh7 vh7Var5 = ipaVar2.m;
                    if (vh7Var5 != null && (sjeVar = vh7Var5.r0) != null && sjeVar.O) {
                        str2 = "webp";
                    } else {
                        str2 = "jpg";
                    }
                    String str9 = hk4.B(i3) + "/" + ipaVar2.g.location.volume_id + "_" + ipaVar2.g.location.local_id + "." + str2;
                    wpaVar.d0(str9, ipaVar2);
                    wpaVar.getFileLoader().k0(false, 16777216, str9, true);
                    wpaVar.g0(ipaVar2.m);
                    return;
                }
            }
            vh7 vh7Var6 = ipaVar2.m;
            String str10 = vh7Var6.k.attachPath;
            TLRPC.Document I03 = vh7Var6.I0();
            if (str10 == null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hk4.B(i3));
                sb3.append("/");
                str10 = qz6.q(sb3, I03.id, ".mp4");
            }
            if (ipaVar2.d != null && I03.dc_id != 0) {
                File file4 = new File(str10);
                if (!file4.exists()) {
                    hk4 fileLoader = wpaVar.getFileLoader();
                    TLRPC.Message message = ipaVar2.m.k;
                    fileLoader.getClass();
                    file4 = hk4.P(message, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message2 = ipaVar2.m.k;
                        String absolutePath = file4.getAbsolutePath();
                        message2.attachPath = absolutePath;
                        ipaVar2.m.y0 = true;
                        str10 = absolutePath;
                    }
                }
                if (file4 == null || (!file4.exists() && ipaVar2.m.I0() != null)) {
                    hk4 fileLoader2 = wpaVar.getFileLoader();
                    TLRPC.Document I04 = ipaVar2.m.I0();
                    fileLoader2.getClass();
                    file4 = hk4.M(I04, null, false, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message3 = ipaVar2.m.k;
                        String absolutePath2 = file4.getAbsolutePath();
                        message3.attachPath = absolutePath2;
                        ipaVar2.m.y0 = true;
                        str10 = absolutePath2;
                    }
                }
                if (file4 == null || (!file4.exists() && ipaVar2.m.I0() != null)) {
                    hk4 fileLoader3 = wpaVar.getFileLoader();
                    TLRPC.Document I05 = ipaVar2.m.I0();
                    fileLoader3.getClass();
                    file4 = hk4.M(I05, null, true, true);
                    if (file4 != null && file4.exists()) {
                        TLRPC.Message message4 = ipaVar2.m.k;
                        String absolutePath3 = file4.getAbsolutePath();
                        message4.attachPath = absolutePath3;
                        ipaVar2.m.y0 = true;
                        str10 = absolutePath3;
                    }
                }
                if (file4 == null || !file4.exists()) {
                    wpaVar.d0(hk4.t(null, I03), ipaVar2);
                    wpaVar.getFileLoader().a0(I03, ipaVar2.K, 3, 0);
                    return;
                }
            }
            String str11 = str10;
            wpaVar.d0(str11, ipaVar2);
            sje sjeVar5 = ipaVar2.m.r0;
            if (sjeVar5 != null) {
                if (!sjeVar5.P) {
                    if (sjeVar5.b()) {
                        wpaVar.getFileLoader().j0(str11, true, false, I03.size, 33554432, false);
                    }
                }
                wpaVar.g0(ipaVar2.m);
            }
            wpaVar.getFileLoader().k0(true, 33554432, str11, false);
            wpaVar.g0(ipaVar2.m);
        } else if (b == 2) {
            String str12 = ipaVar2.l;
            if (str12 != null) {
                wpaVar.d0(str12, ipaVar2);
                nz5.z().I(wpaVar.currentAccount, ipaVar2.l, "gif");
                return;
            }
            TLMethod tLMethod6 = ipaVar2.c;
            if (tLMethod6 != null) {
                if (tLMethod6 instanceof TLRPC.TL_messages_sendMedia) {
                    inputMedia3 = ((TLRPC.TL_messages_sendMedia) tLMethod6).media;
                } else if (tLMethod6 instanceof y1d) {
                    inputMedia3 = ((y1d) tLMethod6).media;
                } else if (tLMethod6 instanceof m3d) {
                    inputMedia3 = ((m3d) tLMethod6).answer.input_media;
                } else {
                    inputMedia3 = ((a5d) tLMethod6).media;
                }
                if (inputMedia3.file == null) {
                    String str13 = ipaVar2.m.k.attachPath;
                    wpaVar.d0(str13, ipaVar2);
                    hk4 fileLoader4 = wpaVar.getFileLoader();
                    if (ipaVar2.c != null) {
                        z4 = false;
                    }
                    fileLoader4.k0(z4, 67108864, str13, false);
                    wpaVar.g0(ipaVar2.m);
                    return;
                } else if (inputMedia3.thumb == null && (photoSize2 = ipaVar2.g) != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                    String str14 = hk4.B(4) + "/" + ipaVar2.g.location.volume_id + "_" + ipaVar2.g.location.local_id + ".jpg";
                    wpaVar.d0(str14, ipaVar2);
                    wpaVar.getFileLoader().k0(false, 16777216, str14, true);
                    wpaVar.g0(ipaVar2.m);
                    return;
                } else {
                    return;
                }
            }
            vh7 vh7Var7 = ipaVar2.m;
            String str15 = vh7Var7.k.attachPath;
            TLRPC.Document I06 = vh7Var7.I0();
            if (ipaVar2.d != null && I06.dc_id != 0) {
                File file5 = new File(str15);
                if (!file5.exists()) {
                    hk4 fileLoader5 = wpaVar.getFileLoader();
                    TLRPC.Message message5 = ipaVar2.m.k;
                    fileLoader5.getClass();
                    file5 = hk4.P(message5, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message6 = ipaVar2.m.k;
                        String absolutePath4 = file5.getAbsolutePath();
                        message6.attachPath = absolutePath4;
                        ipaVar2.m.y0 = true;
                        str15 = absolutePath4;
                    }
                }
                if (file5 == null || (!file5.exists() && ipaVar2.m.I0() != null)) {
                    hk4 fileLoader6 = wpaVar.getFileLoader();
                    TLRPC.Document I07 = ipaVar2.m.I0();
                    fileLoader6.getClass();
                    file5 = hk4.M(I07, null, false, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message7 = ipaVar2.m.k;
                        String absolutePath5 = file5.getAbsolutePath();
                        message7.attachPath = absolutePath5;
                        ipaVar2.m.y0 = true;
                        str15 = absolutePath5;
                    }
                }
                if (file5 == null || (!file5.exists() && ipaVar2.m.I0() != null)) {
                    hk4 fileLoader7 = wpaVar.getFileLoader();
                    TLRPC.Document I08 = ipaVar2.m.I0();
                    fileLoader7.getClass();
                    file5 = hk4.M(I08, null, true, true);
                    if (file5 != null && file5.exists()) {
                        TLRPC.Message message8 = ipaVar2.m.k;
                        String absolutePath6 = file5.getAbsolutePath();
                        message8.attachPath = absolutePath6;
                        ipaVar2.m.y0 = true;
                        str15 = absolutePath6;
                    }
                }
                if (file5 == null || !file5.exists()) {
                    wpaVar.d0(hk4.t(null, I06), ipaVar2);
                    wpaVar.getFileLoader().a0(I06, ipaVar2.K, 3, 0);
                    return;
                }
            }
            wpaVar.d0(str15, ipaVar2);
            wpaVar.getFileLoader().k0(true, 67108864, str15, false);
            wpaVar.g0(ipaVar2.m);
        } else if (b == 3) {
            String str16 = ipaVar2.m.k.attachPath;
            wpaVar.d0(str16, ipaVar2);
            hk4 fileLoader8 = wpaVar.getFileLoader();
            if (ipaVar2.c == null) {
                z3 = true;
            }
            fileLoader8.k0(z3, 50331648, str16, true);
            wpaVar.g0(ipaVar2.m);
        } else if (b == 4) {
            if (i < 0) {
                z = true;
            } else {
                z = false;
            }
            if (!ipaVar2.p && !ipaVar2.q) {
                if (!ipaVar2.x.isEmpty()) {
                    TLRPC.Message message9 = ((vh7) w50.g(1, ipaVar2.x)).k;
                    if (ipaVar2.G != 0) {
                        z3 = true;
                    }
                    wpaVar.e0(message9, z3);
                }
            } else {
                if (i < 0) {
                    i2 = ipaVar2.x.size() - 1;
                } else {
                    i2 = i;
                }
                vh7 vh7Var8 = (vh7) ipaVar2.x.get(i2);
                TLRPC.Document I09 = vh7Var8.I0();
                if (I09 == null && (vh7.q1(vh7Var8) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) vh7.q1(vh7Var8);
                    if (i2 >= tL_messageMediaPaidMedia.extended_media.size()) {
                        messageExtendedMedia = null;
                    } else {
                        messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i2);
                    }
                    if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                        messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                    } else {
                        messageMedia = null;
                    }
                    I09 = messageMedia == null ? null : messageMedia.document;
                }
                if (I09 == null && (vh7.q1(vh7Var8) instanceof TLRPC.TL_messageMediaPoll)) {
                    TLRPC.MessageMedia f = ey8.f((TLRPC.TL_messageMediaPoll) vh7.q1(vh7Var8), ((Integer) ipaVar2.C.get(i2)).intValue());
                    if (f == null) {
                        document = null;
                    } else {
                        document = f.document;
                    }
                    I09 = document;
                }
                if (I09 != null) {
                    sje sjeVar6 = ipaVar2.o;
                    if (sjeVar6 != null && sjeVar6.b() && ipaVar2.p) {
                        String str17 = vh7Var8.k.attachPath;
                        if (str17 == null) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(hk4.B(4));
                            sb4.append("/");
                            str17 = qz6.q(sb4, I09.id, ".mp4");
                        }
                        wpaVar.d0(str17, ipaVar2);
                        ipaVar2.E.put(vh7Var8, str17);
                        ipaVar2.E.put(str17.concat("_i"), vh7Var8);
                        TLRPC.PhotoSize photoSize4 = ipaVar2.g;
                        if (photoSize4 != null && photoSize4.location != null) {
                            ipaVar2.E.put(str17.concat("_t"), ipaVar2.g);
                        }
                        TLRPC.PhotoSize photoSize5 = ipaVar2.i;
                        if (photoSize5 != null && photoSize5.location != null) {
                            ipaVar2.E.put(str17.concat("_ct"), ipaVar2.i);
                        }
                        ipaVar2.o.getClass();
                        MediaController.x().e0(vh7Var8, false, true, false);
                        ipaVar2.m = vh7Var8;
                        wpaVar.g0(vh7Var8);
                    } else {
                        String str18 = vh7Var8.k.attachPath;
                        if (str18 != null) {
                            str = "_i";
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(hk4.B(4));
                            sb5.append("/");
                            str = "_i";
                            str18 = qz6.q(sb5, I09.id, ".mp4");
                        }
                        TLMethod tLMethod7 = ipaVar2.c;
                        if (tLMethod7 != null) {
                            if (tLMethod7 instanceof abd) {
                                abd abdVar = (abd) tLMethod7;
                                inputPeer = abdVar.peer;
                                inputMedia = abdVar.multi_media.get(i2).media;
                            } else if (tLMethod7 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod7;
                                inputPeer = tL_messages_sendMedia2.peer;
                                TLRPC.InputMedia inputMedia6 = tL_messages_sendMedia2.media;
                                if (inputMedia6 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia6).extended_media.get(i2);
                                } else {
                                    if (inputMedia6 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = ey8.e((TLRPC.TL_inputMediaPoll) inputMedia6, ((Integer) ipaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else if (tLMethod7 instanceof y1d) {
                                y1d y1dVar2 = (y1d) tLMethod7;
                                inputPeer = y1dVar2.peer;
                                TLRPC.InputMedia inputMedia7 = y1dVar2.media;
                                if (inputMedia7 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    inputMedia = ((TLRPC.TL_inputMediaPaidMedia) inputMedia7).extended_media.get(i2);
                                } else {
                                    if (inputMedia7 instanceof TLRPC.TL_inputMediaPoll) {
                                        inputMedia = ey8.e((TLRPC.TL_inputMediaPoll) inputMedia7, ((Integer) ipaVar2.C.get(i2)).intValue());
                                    }
                                    inputMedia = null;
                                }
                            } else {
                                inputMedia = null;
                                inputPeer = null;
                            }
                            if (inputMedia != null && inputMedia.file == null && !(inputMedia instanceof TLRPC.TL_inputMediaDocument) && ipaVar2.p) {
                                wpaVar.d0(str18, ipaVar2);
                                ipaVar2.E.put(vh7Var8, str18);
                                ipaVar2.E.put(str18, inputMedia);
                                ipaVar2.E.put(str18.concat(str), vh7Var8);
                                TLRPC.PhotoSize photoSize6 = ipaVar2.g;
                                if (photoSize6 != null && photoSize6.location != null) {
                                    ipaVar2.E.put(str18.concat("_t"), ipaVar2.g);
                                }
                                TLRPC.PhotoSize photoSize7 = ipaVar2.i;
                                if (photoSize7 != null && photoSize7.location != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(hk4.B(4));
                                    sb6.append("/");
                                    sb6.append(ipaVar2.i.location.volume_id);
                                    sb6.append("_");
                                    String j = ayb.j(sb6, ipaVar2.i.location.local_id, ".jpg");
                                    ipaVar2.E.put(str18.concat("_ct"), ipaVar2.i);
                                    ipaVar2.E.put(j.concat("_doc"), str18);
                                }
                                sje sjeVar7 = vh7Var8.r0;
                                if (sjeVar7 != null && sjeVar7.b()) {
                                    wpaVar.getFileLoader().j0(str18, false, false, I09.size, 33554432, false);
                                } else {
                                    wpaVar.getFileLoader().k0(false, 33554432, str18, false);
                                }
                                wpaVar.g0(vh7Var8);
                            } else {
                                String str19 = str;
                                String str20 = str18;
                                TLRPC.PhotoSize photoSize8 = ipaVar2.i;
                                if (photoSize8 != null) {
                                    photoSize = photoSize8;
                                    if (ipaVar2.j == null && inputMedia != null && inputMedia.video_cover == null) {
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(hk4.B(4));
                                        sb7.append("/");
                                        TLRPC.InputMedia inputMedia8 = inputMedia;
                                        sb7.append(ipaVar2.i.location.volume_id);
                                        sb7.append("_");
                                        sb7.append(ipaVar2.i.location.local_id);
                                        sb7.append(".jpg");
                                        String sb8 = sb7.toString();
                                        wpaVar.d0(sb8, ipaVar2);
                                        TLRPC.PhotoSize photoSize9 = ipaVar2.i;
                                        if (photoSize9 != null && photoSize9.location != null) {
                                            StringBuilder sb9 = new StringBuilder();
                                            sb9.append(hk4.B(4));
                                            sb9.append("/");
                                            sb9.append(ipaVar2.i.location.volume_id);
                                            sb9.append("_");
                                            String j2 = ayb.j(sb9, ipaVar2.i.location.local_id, ".jpg");
                                            ipaVar2.E.put(str20.concat("_ct"), ipaVar2.i);
                                            ipaVar2.E.put(j2.concat("_doc"), str20);
                                        }
                                        ipaVar2.E.put(sb8.concat("_o"), str20);
                                        ipaVar2.E.put(str20.concat(str19), vh7Var8);
                                        ipaVar2.E.put(vh7Var8, sb8);
                                        ipaVar2.E.put(sb8, inputMedia8);
                                        wpaVar.getFileLoader().k0(false, 16777216, sb8, true);
                                        wpaVar.g0(vh7Var8);
                                    } else {
                                        inputMedia2 = inputMedia;
                                        vh7Var = vh7Var8;
                                    }
                                } else {
                                    inputMedia2 = inputMedia;
                                    vh7Var = vh7Var8;
                                    photoSize = photoSize8;
                                }
                                if (photoSize != null && ipaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null && (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) && inputMedia2.file != null && (ipaVar2.c instanceof abd) && (arrayList = ipaVar2.D) != null && i2 >= 0 && i2 < arrayList.size() && Boolean.TRUE.equals(ipaVar2.D.get(i2))) {
                                    TLRPC.InputFile inputFile4 = ipaVar2.j;
                                    inputMedia2.flags &= -65;
                                    inputMedia2.video_cover = null;
                                    ?? tLMethod8 = new TLMethod();
                                    tLMethod8.peer = inputPeer;
                                    tLMethod8.media = inputMedia2;
                                    ipaVar2 = ipaVar;
                                    wpaVar.getConnectionsManager().sendRequest(tLMethod8, new ov(wpaVar, inputFile4, (TLRPC.TL_inputMediaUploadedDocument) inputMedia2, ipaVar, i2, str20));
                                    wpaVar = this;
                                } else if (ipaVar2.i != null && ipaVar2.j != null && inputMedia2 != null && inputMedia2.video_cover == null) {
                                    ?? tLMethod9 = new TLMethod();
                                    tLMethod9.peer = inputPeer;
                                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto2 = new TLRPC.TL_inputMediaUploadedPhoto();
                                    tL_inputMediaUploadedPhoto2.file = ipaVar2.j;
                                    tLMethod9.media = tL_inputMediaUploadedPhoto2;
                                    wpaVar = this;
                                    getConnectionsManager().sendRequest(tLMethod9, new dq0(wpaVar, inputMedia2, ipaVar2, str20, vh7Var, (byte) 16));
                                } else {
                                    wpaVar = this;
                                    TLRPC.InputMedia inputMedia9 = inputMedia2;
                                    if (ipaVar2.g != null) {
                                        String str21 = hk4.B(4) + "/" + ipaVar2.g.location.volume_id + "_" + ipaVar2.g.location.local_id + ".jpg";
                                        wpaVar.d0(str21, ipaVar2);
                                        ipaVar2.E.put(str21.concat("_o"), str20);
                                        ipaVar2.E.put(vh7Var, str21);
                                        ipaVar2.E.put(str21, inputMedia9);
                                        wpaVar.getFileLoader().k0(false, 16777216, str21, true);
                                        wpaVar.g0(vh7Var);
                                    }
                                }
                            }
                        } else {
                            String str22 = str18;
                            wpaVar.d0(str22, ipaVar2);
                            ipaVar2.E.put(vh7Var8, str22);
                            ipaVar2.E.put(str22, ((TLRPC.TL_messages_sendEncryptedMultiMedia) ipaVar2.d).files.get(i2));
                            ipaVar2.E.put(str22.concat(str), vh7Var8);
                            TLRPC.PhotoSize photoSize10 = ipaVar2.g;
                            if (photoSize10 != null && photoSize10.location != null) {
                                ipaVar2.E.put(str22.concat("_t"), ipaVar2.g);
                            }
                            sje sjeVar8 = vh7Var8.r0;
                            if (sjeVar8 != null && sjeVar8.b()) {
                                wpaVar.getFileLoader().j0(str22, true, false, I09.size, 33554432, false);
                            } else {
                                wpaVar.getFileLoader().k0(true, 33554432, str22, false);
                            }
                            wpaVar.g0(vh7Var8);
                        }
                    }
                    inputFile = null;
                    ipaVar2.o = null;
                    ipaVar2.g = null;
                    ipaVar2.i = null;
                } else {
                    String str23 = ipaVar2.l;
                    if (str23 != null) {
                        wpaVar.d0(str23, ipaVar2);
                        ipaVar2.E.put(vh7Var8, ipaVar2.l);
                        ipaVar2.E.put(ipaVar2.l, vh7Var8);
                        nz5.z().I(wpaVar.currentAccount, ipaVar2.l, "file");
                        inputFile = null;
                        ipaVar2.l = null;
                    } else {
                        TLMethod tLMethod10 = ipaVar2.c;
                        if (tLMethod10 instanceof abd) {
                            tLObject = ((abd) tLMethod10).multi_media.get(i2).media;
                        } else {
                            if (tLMethod10 instanceof TLRPC.TL_messages_sendMedia) {
                                TLRPC.InputMedia inputMedia10 = ((TLRPC.TL_messages_sendMedia) tLMethod10).media;
                                if (inputMedia10 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia10).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia11 = ((TLRPC.TL_messages_sendMedia) tLMethod10).media;
                                    if (inputMedia11 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = ey8.e((TLRPC.TL_inputMediaPoll) inputMedia11, ((Integer) ipaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            if (tLMethod10 instanceof y1d) {
                                TLRPC.InputMedia inputMedia12 = ((y1d) tLMethod10).media;
                                if (inputMedia12 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                    tLObject = ((TLRPC.TL_inputMediaPaidMedia) inputMedia12).extended_media.get(i2);
                                } else {
                                    TLRPC.InputMedia inputMedia13 = ((y1d) tLMethod10).media;
                                    if (inputMedia13 instanceof TLRPC.TL_inputMediaPoll) {
                                        tLObject = ey8.e((TLRPC.TL_inputMediaPoll) inputMedia13, ((Integer) ipaVar2.C.get(i2)).intValue());
                                    }
                                }
                            }
                            tLObject = ((TLRPC.TL_messages_sendEncryptedMultiMedia) ipaVar2.d).files.get(i2);
                        }
                        hk4.I(wpaVar.currentAccount);
                        String file6 = hk4.L(ipaVar2.g).toString();
                        wpaVar.d0(file6, ipaVar2);
                        ipaVar2.E.put(file6, tLObject);
                        ipaVar2.E.put(vh7Var8, file6);
                        hk4 fileLoader9 = wpaVar.getFileLoader();
                        if (ipaVar2.d != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fileLoader9.k0(z2, 16777216, file6, true);
                        wpaVar.g0(vh7Var8);
                        inputFile = null;
                        ipaVar2.g = null;
                    }
                }
                ipaVar2.j = inputFile;
                ipaVar2.p = false;
                ipaVar2.q = false;
            }
            wpaVar.s0(ipaVar2, z);
        } else if (b == 5) {
            String str24 = "stickerset_" + ipaVar2.m.i1();
            ?? tLMethod11 = new TLMethod();
            tLMethod11.stickerset = (TLRPC.InputStickerSet) ipaVar2.K;
            wpaVar.getConnectionsManager().sendRequest(tLMethod11, new ui8((a38) wpaVar, (Object) ipaVar2, str24, (byte) 12));
            wpaVar.d0(str24, ipaVar2);
        }
    }

    public final void M(TLMethod tLMethod, vh7 vh7Var, String str, ipa ipaVar, Object obj, HashMap hashMap, boolean z) {
        N(tLMethod, vh7Var, str, null, false, ipaVar, obj, hashMap, z);
    }

    public final void N(TLMethod tLMethod, final vh7 vh7Var, final String str, final ipa ipaVar, final boolean z, final ipa ipaVar2, final Object obj, final HashMap hashMap, final boolean z2) {
        ipa x;
        ArrayList arrayList;
        TLMethod tLMethod2 = tLMethod;
        if (tLMethod2 instanceof m3d) {
            m3d m3dVar = (m3d) tLMethod;
            TLRPC.InputMedia inputMedia = m3dVar.answer.input_media;
            if (!(inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) && !(inputMedia instanceof TLRPC.TL_inputMediaUploadedPhoto)) {
                tLMethod2 = tLMethod;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.peer = m3dVar.peer;
                tLMethod3.media = m3dVar.answer.input_media;
                getConnectionsManager().sendRequest(tLMethod3, new ioa(this, m3dVar, tLMethod, vh7Var, str, ipaVar, z, ipaVar2, obj, hashMap, z2));
                return;
            }
        }
        int i = 0;
        boolean z3 = false;
        if (!(tLMethod2 instanceof a5d) && z && (x = x(vh7Var.i1(), vh7.E0(vh7Var.k))) != null) {
            if (ipaVar != null) {
                z3 = ipaVar.H;
            }
            ?? obj2 = new Object();
            obj2.a = tLMethod2;
            obj2.b = vh7Var;
            obj2.d = str;
            obj2.g = ipaVar2;
            obj2.h = obj;
            obj2.i = z3;
            ArrayList arrayList2 = x.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                x.b = arrayList2;
            }
            arrayList2.add(obj2);
            if (ipaVar != null && (arrayList = ipaVar.b) != null) {
                x.b.addAll(arrayList);
                return;
            }
            return;
        }
        TLRPC.Message message = vh7Var.k;
        e0(message, z2);
        sgb v = sgb.v(this.currentAccount, false);
        nna nnaVar = new nna(this, tLMethod2, vh7Var, str, ipaVar, z, ipaVar2, obj, hashMap, z2, (byte) 1);
        if (vh7Var.k != null) {
            int i1 = vh7Var.i1();
            if (sgb.l(tLMethod) > 0 && v.Q.remove(Integer.valueOf(i1))) {
                v.R.put(Integer.valueOf(i1), nnaVar);
                return;
            }
        }
        if (qs0.b(this.currentAccount).a(tLMethod, Collections.singletonList(vh7Var), new nna(this, tLMethod, vh7Var, str, ipaVar, z, ipaVar2, obj, hashMap, z2, (byte) 2))) {
            if (kb4.g(this.currentAccount).a(tLMethod, Collections.singletonList(vh7Var), new qhe() {
                @Override
                public final void a(Object obj3) {
                    boolean z4 = z2;
                    wpa.this.N((TLMethod) obj3, vh7Var, str, ipaVar, z, ipaVar2, obj, hashMap, z4);
                }
            })) {
                ConnectionsManager connectionsManager = getConnectionsManager();
                ioa ioaVar = new ioa(this, tLMethod, vh7Var, str, ipaVar, z, ipaVar2, obj, hashMap, z2, message);
                m6a m6aVar = new m6a(this, message, (byte) 8);
                if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
                    i = 128;
                }
                message.reqId = connectionsManager.sendRequest(tLMethod, ioaVar, m6aVar, i | 68);
                if (ipaVar != null) {
                    ipaVar.d();
                }
            }
        }
    }

    public final void O(final TLMethod tLMethod, final ArrayList arrayList, final ArrayList arrayList2, final ArrayList arrayList3, final ipa ipaVar, final boolean z) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e0(((vh7) arrayList.get(i)).k, z);
        }
        if (!sgb.v(this.currentAccount, false).a(tLMethod, arrayList, new Runnable(this) {
            public final wpa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ipaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ipaVar, z);
                        return;
                }
            }
        }) || !qs0.b(this.currentAccount).a(tLMethod, arrayList, new Runnable(this) {
            public final wpa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r8) {
                    case 0:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ipaVar, z);
                        return;
                    default:
                        this.b.O(tLMethod, arrayList, arrayList2, arrayList3, ipaVar, z);
                        return;
                }
            }
        }) || !kb4.g(this.currentAccount).a(tLMethod, arrayList, new z69(this, arrayList, arrayList2, arrayList3, ipaVar, z))) {
            return;
        }
        getConnectionsManager().sendRequest(tLMethod, new qt6(this, arrayList3, tLMethod, arrayList, arrayList2, ipaVar, z), (QuickAckDelegate) null, 68);
    }

    public final void P(long j, Uri uri, ArrayList arrayList, ae6 ae6Var) {
        if (this.H.f(j) != null) {
            ae6Var.run(0L);
            return;
        }
        if (dm3.y(j)) {
            long j2 = -j;
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
            if (O0 != null && !O0.megagroup) {
                getMessagesController().R(null, j2, null, new mv(this, uri, arrayList, ae6Var, (byte) 22), null);
                return;
            }
        }
        new Thread(new un7(this, arrayList, j, uri, ae6Var, (byte) 14)).start();
    }

    public final void a(e5d e5dVar, long j) {
        if (j != 0) {
            TLRPC.InputPeer n1 = getMessagesController().n1(j);
            TLRPC.InputReplyTo inputReplyTo = e5dVar.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = n1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            e5dVar.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = n1;
        }
    }

    public final void b(zad zadVar, long j) {
        if (j != 0) {
            TLRPC.InputPeer n1 = getMessagesController().n1(j);
            TLRPC.InputReplyTo inputReplyTo = zadVar.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = n1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            zadVar.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = n1;
        }
    }

    public final void b0(vh7 vh7Var, long j, long j2, long j3, kk7 kk7Var) {
        TLRPC.WebPage webPage;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
            TLRPC.MessageMedia messageMedia = message.media;
            ArrayList arrayList = null;
            r4 = null;
            r4 = null;
            HashMap hashMap = null;
            arrayList = null;
            if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty) && !(messageMedia instanceof TLRPC.TL_messageMediaWebPage) && !(messageMedia instanceof TLRPC.TL_messageMediaGame) && !(messageMedia instanceof TLRPC.TL_messageMediaInvoice)) {
                if (dm3.B(j)) {
                    TLRPC.Message message2 = vh7Var.k;
                    if (message2.peer_id != null) {
                        TLRPC.MessageMedia messageMedia2 = message2.media;
                        if ((messageMedia2.photo instanceof TLRPC.TL_photo) || (messageMedia2.document instanceof TLRPC.TL_document)) {
                            hashMap = new HashMap();
                            hashMap.put("parentObject", "sent_" + vh7Var.k.peer_id.channel_id + "_" + vh7Var.i1() + "_" + vh7.E0(vh7Var.k) + "_" + vh7Var.D + "_" + vh7Var.Z1());
                        }
                    }
                }
                HashMap hashMap2 = hashMap;
                TLRPC.Message message3 = vh7Var.k;
                TLRPC.MessageMedia messageMedia3 = message3.media;
                TLRPC.Photo photo = messageMedia3.photo;
                if (photo instanceof TLRPC.TL_photo) {
                    upa c = upa.c(null, message3.message, null, (TLRPC.TL_photo) photo, null, null, null, null, null, null, j, null, vh7Var.C, null, null, true, null, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, vh7Var, null, false, false);
                    c.S = j2;
                    c.T = j3;
                    c.V = kk7Var;
                    q0(c);
                    return;
                }
                TLRPC.Document document = messageMedia3.document;
                if (document instanceof TLRPC.TL_document) {
                    upa f = upa.f((TLRPC.TL_document) document, null, message3.attachPath, j, vh7Var.C, null, message3.message, message3.entities, null, hashMap2, true, 0, 0, messageMedia3.ttl_seconds, vh7Var, null, false);
                    f.S = j2;
                    f.T = j3;
                    f.V = kk7Var;
                    q0(f);
                } else if (!(messageMedia3 instanceof TLRPC.TL_messageMediaVenue) && !(messageMedia3 instanceof TLRPC.TL_messageMediaGeo)) {
                    if (messageMedia3.phone_number != null) {
                        TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                        TLRPC.MessageMedia messageMedia4 = vh7Var.k.media;
                        tL_userContact_old2.phone = messageMedia4.phone_number;
                        tL_userContact_old2.first_name = messageMedia4.first_name;
                        tL_userContact_old2.last_name = messageMedia4.last_name;
                        tL_userContact_old2.id = messageMedia4.user_id;
                        upa g = upa.g(tL_userContact_old2, j, vh7Var.C, null, null, null, true, 0, 0);
                        g.T = j3;
                        g.V = kk7Var;
                        g.S = j2;
                        q0(g);
                    } else if (!dm3.B(j)) {
                        p0(qz6.s(vh7Var), j, true, false, true, 0, 0, null, -1, j2, j3, kk7Var);
                    }
                } else {
                    upa d = upa.d(messageMedia3, j, vh7Var.C, null, null, null, true, 0);
                    d.S = j2;
                    d.T = j3;
                    d.V = kk7Var;
                    q0(d);
                }
            } else if (message.message != null) {
                if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                    webPage = messageMedia.webpage;
                } else {
                    webPage = null;
                }
                ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < vh7Var.k.entities.size(); i++) {
                        TLRPC.MessageEntity messageEntity = vh7Var.k.entities.get(i);
                        if ((messageEntity instanceof TLRPC.TL_messageEntityBold) || (messageEntity instanceof TLRPC.TL_messageEntityItalic) || (messageEntity instanceof TLRPC.TL_messageEntityPre) || (messageEntity instanceof TLRPC.TL_messageEntityCode) || (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) || (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                            arrayList.add(messageEntity);
                        }
                    }
                }
                upa b = upa.b(vh7Var.k.message, j, vh7Var.C, null, webPage, true, arrayList, null, null, true, 0, 0, null, false);
                b.S = j2;
                b.T = j3;
                b.V = kk7Var;
                q0(b);
            } else if (dm3.B(j)) {
                p0(qz6.s(vh7Var), j, true, false, true, 0, 0, null, -1, j2, j3, kk7Var);
            }
        }
    }

    public final void c(abd abdVar, long j) {
        if (j != 0) {
            TLRPC.InputPeer n1 = getMessagesController().n1(j);
            TLRPC.InputReplyTo inputReplyTo = abdVar.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = n1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            abdVar.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = n1;
            abdVar.flags |= 1;
        }
    }

    public final void c0(int i) {
        SparseArray sparseArray = this.b;
        int size = sparseArray.size();
        sparseArray.remove(i);
        if (size != 0 && sparseArray.size() == 0) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new xq7(messagesStorage, (byte) 27));
        }
    }

    public final void d(TLRPC.TL_messages_sendMedia tL_messages_sendMedia, long j) {
        if (j != 0) {
            TLRPC.InputPeer n1 = getMessagesController().n1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMedia.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = n1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMedia.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = n1;
            tL_messages_sendMedia.flags |= 1;
        }
    }

    public final void d0(String str, ipa ipaVar) {
        HashMap hashMap = this.a;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            hashMap.put(str, arrayList);
        }
        arrayList.add(ipaVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(TLRPC.TL_messages_sendMessage tL_messages_sendMessage, long j) {
        if (j != 0) {
            TLRPC.InputPeer n1 = getMessagesController().n1(j);
            TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMessage.reply_to;
            if (inputReplyTo != null) {
                if (inputReplyTo instanceof TLRPC.TL_inputReplyToMessage) {
                    inputReplyTo.monoforum_peer_id = n1;
                    inputReplyTo.flags |= 32;
                    return;
                }
                return;
            }
            TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
            tL_messages_sendMessage.reply_to = tL_inputReplyToMonoForum;
            tL_inputReplyToMonoForum.monoforum_peer_id = n1;
            tL_messages_sendMessage.flags |= 1;
        }
    }

    public final void e0(TLRPC.Message message, boolean z) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            an.h3(new aoa(this, message, z, (byte) 2));
        } else {
            f0(message, z);
        }
    }

    public final void f(vh7 vh7Var) {
        ArrayList s = qz6.s(vh7Var);
        if (vh7Var != null && vh7Var.D == 29) {
            ipa ipaVar = null;
            for (Map.Entry entry : this.a.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                for (int i = 0; i < arrayList.size(); i++) {
                    ipa ipaVar2 = (ipa) arrayList.get(i);
                    if (ipaVar2.e == 4) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= ipaVar2.x.size()) {
                                break;
                            } else if (((vh7) ipaVar2.x.get(i2)).i1() == vh7Var.i1()) {
                                ipaVar = ipaVar2;
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (ipaVar == null) {
                    }
                }
            }
            if (ipaVar != null) {
                s.clear();
                s.addAll(ipaVar.x);
            }
        }
        g(s);
    }

    public final void f0(TLRPC.Message message, boolean z) {
        boolean z2;
        if (message != null) {
            int i = message.id;
            if (i > 0) {
                this.d.put(i, message);
                return;
            }
            SparseArray sparseArray = this.c;
            if (sparseArray.indexOfKey(i) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i0(message.id, z);
            sparseArray.put(message.id, message);
            if (!z && !z2 && !vh7.o3(message)) {
                long E0 = vh7.E0(message);
                fv6 fv6Var = this.f;
                fv6Var.k(E0, Integer.valueOf(((Integer) fv6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(e38.p1, new Object[0]);
            }
        }
    }

    public final void g(ArrayList arrayList) {
        HashMap hashMap;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        vh7 vh7Var;
        int i5;
        String G;
        TLRPC.Message message;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        long j2 = 0;
        int i8 = 0;
        boolean z2 = false;
        while (true) {
            int size = arrayList.size();
            hashMap = this.a;
            if (i8 >= size) {
                break;
            }
            vh7 vh7Var2 = (vh7) arrayList.get(i8);
            if (vh7Var2.r1) {
                i3 = 1;
            } else {
                i3 = i6;
            }
            long E0 = vh7.E0(vh7Var2.k);
            arrayList4.add(Integer.valueOf(vh7Var2.i1()));
            if (vh7.m4(vh7Var2.k)) {
                i7 = vh7.M1(vh7Var2.k);
            }
            TLRPC.Message h0 = h0(vh7Var2.i1(), vh7Var2.r1);
            if (h0 != null) {
                getConnectionsManager().cancelRequest(h0.reqId, true);
            }
            sgb v = sgb.v(this.currentAccount, z);
            ngb ngbVar = v.N;
            ArrayList arrayList5 = arrayList4;
            if (ngbVar != null && ngbVar.b == vh7.E0(vh7Var2.k)) {
                ngb ngbVar2 = v.N;
                int i1 = vh7Var2.i1();
                mgb mgbVar = ngbVar2.p;
                k51 k51Var = ngbVar2.d;
                i4 = i8;
                HashSet hashSet = ngbVar2.k;
                j = E0;
                if (!ngbVar2.n && !ngbVar2.o) {
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            vh7Var = (vh7) it.next();
                            Iterator it2 = it;
                            if (vh7Var.i1() == i1) {
                                hashSet.remove(vh7Var);
                                break;
                            }
                            it = it2;
                        } else {
                            vh7Var = null;
                            break;
                        }
                    }
                    if (hashSet.isEmpty()) {
                        ngbVar2.n = true;
                        ngbVar2.c.b();
                        v.N = null;
                    } else {
                        ngbVar2.g--;
                        if (vh7Var != null && (message = vh7Var.k) != null) {
                            ngbVar2.h -= message.paid_message_stars;
                        }
                        rgb rgbVar = ngbVar2.f;
                        if (rgbVar != null) {
                            rgbVar.b = 3000L;
                            an.r(mgbVar);
                            an.i3(mgbVar, 3000L);
                        }
                        ip ipVar = k51Var.b;
                        int i9 = ngbVar2.g;
                        if (i9 == 1) {
                            G = qo6.M0(2131747268, null);
                            i5 = 0;
                        } else {
                            i5 = 0;
                            G = qo6.G(i9, "PaidMessageSentTitle", new Object[0]);
                        }
                        ipVar.setText(G);
                        k51Var.c.setText(an.X2(qo6.H(',', "PaidMessageSentSubtitle", Math.max(i5, (int) ngbVar2.h))));
                        k51Var.a.d();
                    }
                }
            } else {
                i4 = i8;
                j = E0;
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                ArrayList arrayList6 = (ArrayList) entry.getValue();
                int i10 = 0;
                while (true) {
                    if (i10 < arrayList6.size()) {
                        ipa ipaVar = (ipa) arrayList6.get(i10);
                        if (ipaVar.e == 4) {
                            vh7 vh7Var3 = null;
                            int i11 = 0;
                            while (true) {
                                if (i11 < ipaVar.x.size()) {
                                    vh7Var3 = (vh7) ipaVar.x.get(i11);
                                    if (vh7Var3.i1() == vh7Var2.i1()) {
                                        i0(vh7Var2.i1(), vh7Var2.r1);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    i11 = -1;
                                    break;
                                }
                            }
                            if (i11 >= 0) {
                                ipaVar.x.remove(i11);
                                ipaVar.z.remove(i11);
                                ipaVar.B.remove(i11);
                                if (!ipaVar.y.isEmpty()) {
                                    ipaVar.y.remove(i11);
                                }
                                TLMethod tLMethod = ipaVar.c;
                                if (tLMethod instanceof abd) {
                                    ((abd) tLMethod).multi_media.remove(i11);
                                } else {
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                        if (inputMedia instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia2 = ((TLRPC.TL_messages_sendMedia) tLMethod).media;
                                            if (inputMedia2 instanceof TLRPC.TL_inputMediaPoll) {
                                                ey8.i((TLRPC.TL_inputMediaPoll) inputMedia2, ((Integer) ipaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    if (tLMethod instanceof y1d) {
                                        TLRPC.InputMedia inputMedia3 = ((y1d) tLMethod).media;
                                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPaidMedia) {
                                            ((TLRPC.TL_inputMediaPaidMedia) inputMedia3).extended_media.remove(i11);
                                        } else {
                                            TLRPC.InputMedia inputMedia4 = ((y1d) tLMethod).media;
                                            if (inputMedia4 instanceof TLRPC.TL_inputMediaPoll) {
                                                ey8.i((TLRPC.TL_inputMediaPoll) inputMedia4, ((Integer) ipaVar.C.get(i11)).intValue());
                                            }
                                        }
                                    }
                                    TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) ipaVar.d;
                                    tL_messages_sendEncryptedMultiMedia.messages.remove(i11);
                                    tL_messages_sendEncryptedMultiMedia.files.remove(i11);
                                }
                                MediaController.x().c(vh7Var2);
                                String str = (String) ipaVar.E.get(vh7Var3);
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                                if (ipaVar.x.isEmpty()) {
                                    ipaVar.d();
                                } else {
                                    if (ipaVar.G == vh7Var2.i1()) {
                                        vh7 vh7Var4 = (vh7) w50.g(1, ipaVar.x);
                                        ipaVar.G = vh7Var4.i1();
                                        vh7Var4.k.params.put("final", "1");
                                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                                        tL_messages_messages.messages.add(vh7Var4.k);
                                        getMessagesStorage().m1(-2, 0, i3, ipaVar.a, 0L, tL_messages_messages, false);
                                    }
                                    if (!arrayList3.contains(ipaVar)) {
                                        arrayList3.add(ipaVar);
                                    }
                                }
                            }
                        } else if (ipaVar.m.i1() == vh7Var2.i1()) {
                            i0(vh7Var2.i1(), vh7Var2.r1);
                            arrayList6.remove(i10);
                            ipaVar.d();
                            MediaController.x().c(ipaVar.m);
                            if (arrayList6.size() == 0) {
                                arrayList2.add((String) entry.getKey());
                                if (ipaVar.d != null) {
                                    z2 = true;
                                }
                            }
                        } else {
                            i10++;
                        }
                    }
                }
            }
            i8 = i4 + 1;
            i6 = i3;
            arrayList4 = arrayList5;
            j2 = j;
            z = false;
        }
        ArrayList arrayList7 = arrayList4;
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            String str2 = (String) arrayList2.get(i12);
            if (str2.startsWith("http")) {
                nz5.z().c(str2);
            } else {
                getFileLoader().b(str2, z2);
            }
            hashMap.remove(str2);
        }
        int size2 = arrayList3.size();
        for (int i13 = 0; i13 < size2; i13++) {
            s0((ipa) arrayList3.get(i13), false);
        }
        if (arrayList.size() == 1 && ((vh7) arrayList.get(0)).k3() && ((vh7) arrayList.get(0)).D1 != null) {
            k0((vh7) arrayList.get(0));
        } else if (arrayList.size() != 1 || !((vh7) arrayList.get(0)).k3() || !((vh7) arrayList.get(0)).e4()) {
            if (!arrayList.isEmpty() && vh7.p5(((vh7) arrayList.get(0)).k)) {
                i2 = 9;
            } else if (!arrayList.isEmpty() && vh7.m4(((vh7) arrayList.get(0)).k)) {
                i2 = 5;
            } else {
                if (i6 != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                getMessagesController().X(arrayList7, null, null, j2, i7, false, i);
            }
            i = i2;
            getMessagesController().X(arrayList7, null, null, j2, i7, false, i);
        }
    }

    public final void g0(vh7 vh7Var) {
        boolean z;
        if (vh7Var != null && vh7Var.i1() <= 0 && !vh7Var.r1) {
            TLRPC.Message message = vh7Var.k;
            int i = message.id;
            SparseArray sparseArray = this.e;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            sparseArray.put(message.id, message);
            if (!z && !vh7.o3(message)) {
                long E0 = vh7.E0(message);
                fv6 fv6Var = this.h;
                fv6Var.k(E0, Integer.valueOf(((Integer) fv6Var.g(E0, 0)).intValue() + 1));
                getNotificationCenter().k(e38.p1, new Object[0]);
            }
        }
    }

    public final TLRPC.Message h0(int i, boolean z) {
        if (i > 0) {
            SparseArray sparseArray = this.d;
            TLRPC.Message message = (TLRPC.Message) sparseArray.get(i);
            if (message != null) {
                sparseArray.remove(i);
            }
            return message;
        }
        SparseArray sparseArray2 = this.c;
        TLRPC.Message message2 = (TLRPC.Message) sparseArray2.get(i);
        if (message2 != null) {
            sparseArray2.remove(i);
            if (!z) {
                long E0 = vh7.E0(message2);
                fv6 fv6Var = this.f;
                Integer num = (Integer) fv6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        fv6Var.l(E0);
                    } else {
                        fv6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(e38.p1, new Object[0]);
                }
            }
        }
        return message2;
    }

    public final void i0(int i, boolean z) {
        if (i <= 0 && !z) {
            SparseArray sparseArray = this.e;
            TLRPC.Message message = (TLRPC.Message) sparseArray.get(i);
            if (message != null) {
                sparseArray.remove(i);
                long E0 = vh7.E0(message);
                fv6 fv6Var = this.h;
                Integer num = (Integer) fv6Var.f(E0);
                if (num != null) {
                    int intValue = num.intValue() - 1;
                    if (intValue <= 0) {
                        fv6Var.l(E0);
                    } else {
                        fv6Var.k(E0, Integer.valueOf(intValue));
                    }
                    getNotificationCenter().k(e38.p1, new Object[0]);
                }
            }
        }
    }

    public final boolean j0(long j, vh7 vh7Var, boolean z) {
        long j2;
        int i = 0;
        if (vh7Var.i1() >= 0) {
            if (vh7Var.k3()) {
                s(vh7Var, null, null, null, null, null, null, null, true, vh7Var.C2(), vh7Var);
                return false;
            }
        } else {
            TLRPC.Message message = vh7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                if (z) {
                    k(vh7Var, null, false);
                }
            } else {
                boolean z2 = messageAction instanceof TLRPC.TL_messageEncryptedAction;
                int i2 = e38.r;
                if (z2) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (vh7.E0(message) & 4294967295L)));
                    if (c1 == null) {
                        getMessagesStorage().R0(vh7Var.r1 ? 1 : 0, vh7Var.k);
                        vh7Var.k.send_state = 2;
                        getNotificationCenter().k(e38.L, Integer.valueOf(vh7Var.i1()));
                        c0(vh7Var.i1());
                        return false;
                    }
                    TLRPC.Message message2 = vh7Var.k;
                    if (message2.random_id == 0) {
                        message2.random_id = D();
                    }
                    TLRPC.DecryptedMessageAction decryptedMessageAction = vh7Var.k.action.encryptedAction;
                    if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL) {
                        getSecretChatHelper().z(c1, vh7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionDeleteMessages) {
                        getSecretChatHelper().t(c1, null, vh7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionFlushHistory) {
                        getSecretChatHelper().r(c1, vh7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNotifyLayer) {
                        getSecretChatHelper().w(c1, vh7Var.k);
                        return true;
                    } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionReadMessages) {
                        getSecretChatHelper().u(c1, null, vh7Var.k);
                        return true;
                    } else {
                        if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) {
                            tfa secretChatHelper = getSecretChatHelper();
                            TLRPC.Message message3 = vh7Var.k;
                            secretChatHelper.getClass();
                            if (c1 instanceof TLRPC.TL_encryptedChat) {
                                TLRPC.TL_decryptedMessageService tL_decryptedMessageService = new TLRPC.TL_decryptedMessageService();
                                if (message3 != null) {
                                    tL_decryptedMessageService.action = message3.action.encryptedAction;
                                } else {
                                    TLRPC.TL_decryptedMessageActionScreenshotMessages tL_decryptedMessageActionScreenshotMessages = new TLRPC.TL_decryptedMessageActionScreenshotMessages();
                                    tL_decryptedMessageService.action = tL_decryptedMessageActionScreenshotMessages;
                                    tL_decryptedMessageActionScreenshotMessages.random_ids = null;
                                    message3 = secretChatHelper.d(c1, tL_decryptedMessageActionScreenshotMessages);
                                    vh7 vh7Var2 = new vh7(secretChatHelper.currentAccount, message3, false, false);
                                    vh7Var2.k.send_state = 1;
                                    vh7Var2.Y1 = true;
                                    secretChatHelper.getMessagesController().G5(0, message3.dialog_id, qz6.s(vh7Var2));
                                    secretChatHelper.getNotificationCenter().k(i2, new Object[0]);
                                }
                                TLRPC.Message message4 = message3;
                                tL_decryptedMessageService.random_id = message4.random_id;
                                secretChatHelper.j(tL_decryptedMessageService, message4, c1, null, null, null);
                                return true;
                            }
                        } else if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionTyping)) {
                            if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionResend) {
                                getSecretChatHelper().y(c1, 0, 0, vh7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionCommitKey) {
                                getSecretChatHelper().s(c1, vh7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAbortKey) {
                                getSecretChatHelper().p(c1, vh7Var.k, 0L);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionRequestKey) {
                                getSecretChatHelper().x(c1, vh7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionAcceptKey) {
                                getSecretChatHelper().q(c1, vh7Var.k);
                                return true;
                            } else if (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionNoop) {
                                getSecretChatHelper().v(c1, vh7Var.k);
                            }
                        }
                        return true;
                    }
                }
                if (messageAction instanceof TLRPC.TL_messageActionScreenshotTaken) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(vh7.E0(vh7Var.k)));
                    int R1 = vh7Var.R1();
                    TLRPC.Message message5 = vh7Var.k;
                    if (b2 != null && R1 != 0 && b2.id != getUserConfig().e()) {
                        ?? tLMethod = new TLMethod();
                        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                        tLMethod.peer = tL_inputPeerUser;
                        tL_inputPeerUser.access_hash = b2.access_hash;
                        tL_inputPeerUser.user_id = b2.id;
                        if (message5 != null) {
                            TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                            tL_inputReplyToMessage.reply_to_msg_id = R1;
                            tLMethod.reply_to = tL_inputReplyToMessage;
                            tLMethod.random_id = message5.random_id;
                        } else {
                            message5 = new TLRPC.TL_messageService();
                            message5.random_id = D();
                            message5.dialog_id = b2.id;
                            message5.unread = true;
                            message5.out = true;
                            int i3 = getUserConfig().i();
                            message5.id = i3;
                            message5.local_id = i3;
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            message5.from_id = tL_peerUser;
                            tL_peerUser.user_id = getUserConfig().e();
                            message5.flags |= 264;
                            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                            message5.reply_to = tL_messageReplyHeader;
                            tL_messageReplyHeader.flags |= 16;
                            tL_messageReplyHeader.reply_to_msg_id = R1;
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            message5.peer_id = tL_peerUser2;
                            tL_peerUser2.user_id = b2.id;
                            message5.date = getConnectionsManager().getCurrentTime();
                            message5.action = new TLRPC.TL_messageActionScreenshotTaken();
                            getUserConfig().u(false);
                        }
                        tLMethod.random_id = message5.random_id;
                        vh7 vh7Var3 = new vh7(this.currentAccount, message5, false, true);
                        vh7Var3.k.send_state = 1;
                        vh7Var3.Y1 = true;
                        getMessagesController().G5(0, message5.dialog_id, qz6.s(vh7Var3));
                        getNotificationCenter().k(i2, new Object[0]);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(message5);
                        getMessagesStorage().o1(arrayList, false, true, false, 0, false, 0, 0L);
                        M(tLMethod, vh7Var3, null, null, null, null, false);
                    }
                }
                if (z) {
                    this.b.put(vh7Var.i1(), vh7Var);
                }
                long E0 = vh7.E0(vh7Var.k);
                TLRPC.Message message6 = vh7Var.k;
                String str = message6.attachPath;
                TLRPC.ReplyMarkup replyMarkup = message6.reply_markup;
                HashMap<String, String> hashMap = message6.params;
                boolean z3 = !message6.silent;
                if (vh7Var.r1) {
                    i = message6.date;
                }
                upa c = upa.c(null, null, null, null, null, null, null, null, null, null, E0, str, null, null, null, true, vh7Var, null, replyMarkup, hashMap, z3, i, 0, 0, null, null, false, false);
                TLRPC.Message message7 = vh7Var.k;
                if (message7 != null) {
                    q4c q4cVar = message7.quick_reply_shortcut;
                    if (q4cVar instanceof r4c) {
                        c.O = ((r4c) q4cVar).shortcut;
                    }
                    c.P = vh7.M1(message7);
                    message7 = vh7Var.k;
                    c.S = message7.paid_message_stars;
                }
                if (message7 != null) {
                    j2 = message7.ephemeralReceiverBotId;
                } else {
                    j2 = 0;
                }
                c.Z = j2;
                c.S = j;
                q0(c);
                return true;
            }
        }
        return false;
    }

    public final void k(vh7 vh7Var, TLRPC.Updates updates, boolean z) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        ArrayList<x9c> arrayList;
        if (vh7Var == null) {
            return;
        }
        long E0 = vh7.E0(vh7Var.k);
        long j = vh7Var.k.random_id;
        boolean z2 = true;
        if (updates != null) {
            ArrayList<x9c> arrayList2 = updates.updates;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    x9c x9cVar = arrayList2.get(i2);
                    i2++;
                    x9c x9cVar2 = x9cVar;
                    if (x9cVar2 instanceof scc) {
                        scc sccVar = (scc) x9cVar2;
                        arrayList = arrayList2;
                        if (sccVar.random_id == j) {
                            i = sccVar.id;
                            break;
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    arrayList2 = arrayList;
                } else {
                    i = 0;
                    break;
                }
            }
            for (int i3 = 0; i3 < updates.updates.size(); i3++) {
                x9c x9cVar3 = updates.updates.get(i3);
                if (x9cVar3 instanceof edc) {
                    edc edcVar = (edc) x9cVar3;
                    message2 = edcVar.message;
                    if ((message2.action instanceof TLRPC.TL_messageActionGramTransfer) && message2.out && dm3.n(message2.peer_id) == E0 && (i == 0 || message2.id == i)) {
                        updates.updates.remove(i3);
                        Utilities.d.b(new ona(this, edcVar, (byte) 2));
                        break;
                    }
                }
            }
            message2 = null;
            if (message2 != null) {
                for (int size2 = updates.updates.size() - 1; size2 >= 0; size2--) {
                    x9c x9cVar4 = updates.updates.get(size2);
                    if ((x9cVar4 instanceof scc) && ((scc) x9cVar4).random_id == j) {
                        updates.updates.remove(size2);
                    }
                }
            }
            message = message2;
        } else {
            i = 0;
            message = null;
        }
        int i4 = vh7Var.k.local_id;
        if (i4 >= 0) {
            i4 = vh7Var.i1();
        }
        int i5 = i4;
        if (message == null) {
            if (vh7Var.i1() > 0) {
                c0(i5);
                h0(i5, false);
                return;
            }
            if (!z && i == 0) {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.id = i5;
                tL_messageService.dialog_id = E0;
                getMessagesStorage().R0(0, tL_messageService);
                vh7Var.k.send_state = 2;
                vh7Var.M1 = true;
                getNotificationCenter().k(e38.L, Integer.valueOf(i5));
            } else {
                at7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ln7(messagesStorage, j, E0, Integer.valueOf(i5), i5, vh7Var.k.date));
                vh7Var.k.send_state = 0;
                vh7Var.M1 = true;
                getNotificationCenter().k(e38.I, Integer.valueOf(i5));
            }
            c0(i5);
            h0(i5, false);
            return;
        }
        message.dialog_id = E0;
        message.local_id = 0;
        message.send_state = 0;
        Integer num = (Integer) getMessagesController().V.get(Long.valueOf(E0));
        if (num == null) {
            num = Integer.valueOf(getMessagesStorage().V(E0, true));
            getMessagesController().V.put(Long.valueOf(E0), num);
        }
        if (num.intValue() >= message.id) {
            z2 = false;
        }
        message.unread = z2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(message);
        getMessagesStorage().a.b(new hn7(this, j, E0, i5, message, arrayList3, vh7Var));
    }

    public final void k0(vh7 vh7Var) {
        vh7Var.q1 = true;
        TLRPC.Message message = vh7Var.k;
        message.media = vh7Var.D1;
        message.message = vh7Var.C1;
        ArrayList<TLRPC.MessageEntity> arrayList = vh7Var.F1;
        message.entities = arrayList;
        message.attachPath = vh7Var.G1;
        message.send_state = 0;
        int i = message.flags;
        if (arrayList != null) {
            message.flags = i | 128;
        } else {
            message.flags = i & (-129);
        }
        vh7Var.D1 = null;
        vh7Var.C1 = null;
        vh7Var.F1 = null;
        vh7Var.G1 = null;
        vh7Var.r0 = null;
        vh7Var.D = -1;
        vh7Var.Z5();
        vh7Var.z = null;
        if (vh7Var.D != 0) {
            vh7Var.l0();
        } else {
            vh7Var.S1 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(vh7Var.k);
        getMessagesStorage().o1(arrayList2, false, true, false, 0, false, vh7Var.r1 ? 1 : 0, 0L);
        getNotificationCenter().k(e38.o0, Long.valueOf(vh7.E0(vh7Var.k)), qz6.s(vh7Var));
    }

    public final void m0(boolean r18, defpackage.vh7 r19, org.telegram.tgnet.tl.TL_keyboard.KeyboardButtonProto r20, defpackage.d4c r21, org.telegram.ui.TwoStepVerificationActivity r22, defpackage.rx1 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.m0(boolean, vh7, org.telegram.tgnet.tl.TL_keyboard$KeyboardButtonProto, d4c, org.telegram.ui.TwoStepVerificationActivity, rx1):void");
    }

    public final void n0(vh7 vh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        if (vh7Var != null && keyboardButtonProto != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(vh7.E0(vh7Var.k));
            sb.append("_");
            sb.append(vh7Var.i1());
            sb.append("_");
            sb.append(Utilities.f(keyboardButtonProto.getData()));
            sb.append("_");
            if (erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                str = "1";
            } else {
                str = "0";
            }
            sb.append(str);
            this.n.put(sb.toString(), vh7Var);
            this.K.n();
        }
    }

    public final TLRPC.TL_inputReplyToMessage o(TLRPC.TL_messageReplyHeader tL_messageReplyHeader) {
        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
        tL_inputReplyToMessage.reply_to_msg_id = tL_messageReplyHeader.reply_to_msg_id;
        int i = tL_messageReplyHeader.flags;
        if ((i & 2) != 0) {
            tL_inputReplyToMessage.flags |= 1;
            tL_inputReplyToMessage.top_msg_id = tL_messageReplyHeader.reply_to_top_id;
        }
        if ((i & 1) != 0) {
            tL_inputReplyToMessage.flags |= 2;
            tL_inputReplyToMessage.reply_to_peer_id = kq7.w1(this.currentAccount).q1(tL_messageReplyHeader.reply_to_peer_id);
        }
        if (tL_messageReplyHeader.quote) {
            ArrayList<TL_iv.RichText> arrayList = tL_messageReplyHeader.quote_rich;
            if (arrayList != null) {
                tL_inputReplyToMessage.quote_rich = arrayList;
            } else if ((tL_messageReplyHeader.flags & 64) != 0) {
                tL_inputReplyToMessage.flags |= 4;
                tL_inputReplyToMessage.quote_text = tL_messageReplyHeader.quote_text;
            }
            if (arrayList == null && (tL_messageReplyHeader.flags & 128) != 0) {
                tL_inputReplyToMessage.flags |= 8;
                tL_inputReplyToMessage.quote_entities = tL_messageReplyHeader.quote_entities;
            }
            if ((tL_messageReplyHeader.flags & 1024) != 0) {
                tL_inputReplyToMessage.flags |= 16;
                tL_inputReplyToMessage.quote_offset = tL_messageReplyHeader.quote_offset;
            }
        }
        if ((tL_messageReplyHeader.flags & 2048) != 0) {
            tL_inputReplyToMessage.flags |= 64;
            tL_inputReplyToMessage.todo_item_id = tL_messageReplyHeader.todo_item_id;
        }
        byte[] bArr = tL_messageReplyHeader.poll_option;
        if (bArr != null) {
            tL_inputReplyToMessage.poll_option = bArr;
        }
        return tL_inputReplyToMessage;
    }

    public final void o0(TLRPC.InputPeer inputPeer, TLRPC.TL_inputMediaGame tL_inputMediaGame, long j, long j2) {
        long D;
        NativeByteBuffer nativeByteBuffer;
        if (inputPeer != null && tL_inputMediaGame != null) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = new TLRPC.TL_messages_sendMedia();
            tL_messages_sendMedia.peer = inputPeer;
            boolean z = inputPeer instanceof TLRPC.TL_inputPeerChannel;
            int i = this.currentAccount;
            if (z) {
                tL_messages_sendMedia.silent = kq7.w1(i).c4.getBoolean("silent_" + (-inputPeer.channel_id), false);
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                tL_messages_sendMedia.silent = kq7.w1(i).c4.getBoolean("silent_" + (-inputPeer.chat_id), false);
            } else {
                tL_messages_sendMedia.silent = kq7.w1(i).c4.getBoolean("silent_" + inputPeer.user_id, false);
            }
            if (j != 0) {
                D = j;
            } else {
                D = D();
            }
            tL_messages_sendMedia.random_id = D;
            tL_messages_sendMedia.message = "";
            tL_messages_sendMedia.media = tL_inputMediaGame;
            long M2 = yg2.M(getMessagesController().O0(Long.valueOf(inputPeer.chat_id)), getMessagesController().P0(inputPeer.chat_id), false);
            if (M2 != mfe.h(this.currentAccount).e()) {
                tL_messages_sendMedia.send_as = getMessagesController().n1(M2);
            }
            long Q1 = getMessagesController().Q1(dm3.m(inputPeer));
            if (Q1 <= 0) {
                Q1 = dm3.j(getMessagesController().T2(dm3.m(inputPeer)));
            }
            if (Q1 > 0) {
                tL_messages_sendMedia.flags |= 2097152;
                tL_messages_sendMedia.allow_paid_stars = Q1;
            }
            if (j2 == 0) {
                NativeByteBuffer nativeByteBuffer2 = null;
                try {
                    nativeByteBuffer = new NativeByteBuffer(inputPeer.getObjectSize() + tL_inputMediaGame.getObjectSize() + 12);
                } catch (Exception e) {
                    e = e;
                }
                try {
                    nativeByteBuffer.writeInt32(3);
                    nativeByteBuffer.writeInt64(j);
                    inputPeer.serializeToStream(nativeByteBuffer);
                    tL_inputMediaGame.serializeToStream(nativeByteBuffer);
                } catch (Exception e2) {
                    e = e2;
                    nativeByteBuffer2 = nativeByteBuffer;
                    mk4.g(e, true);
                    nativeByteBuffer = nativeByteBuffer2;
                    j2 = getMessagesStorage().B(nativeByteBuffer);
                    getConnectionsManager().sendRequest(tL_messages_sendMedia, new pz2(this, j2, (byte) 5));
                }
                j2 = getMessagesStorage().B(nativeByteBuffer);
            }
            getConnectionsManager().sendRequest(tL_messages_sendMedia, new pz2(this, j2, (byte) 5));
        }
    }

    public final TLRPC.TL_inputReplyToStory p(TL_stories.StoryItem storyItem) {
        TLRPC.TL_inputReplyToStory tL_inputReplyToStory = new TLRPC.TL_inputReplyToStory();
        tL_inputReplyToStory.story_id = storyItem.id;
        tL_inputReplyToStory.peer = getMessagesController().n1(storyItem.dialogId);
        return tL_inputReplyToStory;
    }

    public final int p0(final java.util.ArrayList r63, long r64, final boolean r66, final boolean r67, final boolean r68, final int r69, final int r70, final defpackage.vh7 r71, final int r72, long r73, final long r75, final defpackage.kk7 r77) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.p0(java.util.ArrayList, long, boolean, boolean, boolean, int, int, vh7, int, long, long, kk7):int");
    }

    public final void q0(defpackage.upa r107) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.q0(upa):void");
    }

    public final void r0(vh7 vh7Var, ArrayList arrayList, jm9 jm9Var, boolean z, boolean z2, e eVar, ts1 ts1Var) {
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji;
        if (vh7Var != null && eVar != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.reaction = new ArrayList<>();
            TLRPC.Message message = vh7Var.k;
            if (message.isThreadMessage && message.fwd_from != null) {
                tLMethod.peer = getMessagesController().n1(vh7Var.d1());
                tLMethod.msg_id = vh7Var.k.fwd_from.saved_from_msg_id;
            } else {
                tLMethod.peer = getMessagesController().n1(vh7.E0(vh7Var.k));
                tLMethod.msg_id = vh7Var.i1();
            }
            tLMethod.add_to_recent = z2;
            if (z2 && jm9Var != null) {
                ArrayList arrayList2 = q57.e0(this.currentAccount).I1;
                if (jm9Var.f != null) {
                    TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                    tL_reactionEmoji.emoticon = jm9Var.f;
                    tL_reactionCustomEmoji = tL_reactionEmoji;
                } else {
                    TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji2 = new TLRPC.TL_reactionCustomEmoji();
                    tL_reactionCustomEmoji2.document_id = jm9Var.g;
                    tL_reactionCustomEmoji = tL_reactionCustomEmoji2;
                }
                arrayList2.add(0, tL_reactionCustomEmoji);
            }
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    jm9 jm9Var2 = (jm9) arrayList.get(i);
                    if (jm9Var2.g != 0) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji3 = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji3.document_id = jm9Var2.g;
                        tLMethod.reaction.add(tL_reactionCustomEmoji3);
                        tLMethod.flags |= 1;
                    } else if (jm9Var2.f != null) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji2 = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji2.emoticon = jm9Var2.f;
                        tLMethod.reaction.add(tL_reactionEmoji2);
                        tLMethod.flags |= 1;
                    }
                }
            }
            if (z) {
                tLMethod.flags |= 2;
                tLMethod.big = true;
            }
            getConnectionsManager().sendRequest(tLMethod, new pk7(this, ts1Var, (byte) 23));
        }
    }

    public final void s(defpackage.vh7 r31, org.telegram.tgnet.TLRPC.TL_inputPollAnswer r32, org.telegram.tgnet.TLRPC.TL_photo r33, defpackage.sje r34, org.telegram.tgnet.TLRPC.TL_document r35, java.lang.String r36, org.telegram.tgnet.TLRPC.PhotoSize r37, java.util.HashMap r38, boolean r39, boolean r40, java.lang.Object r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.s(vh7, org.telegram.tgnet.TLRPC$TL_inputPollAnswer, org.telegram.tgnet.TLRPC$TL_photo, sje, org.telegram.tgnet.TLRPC$TL_document, java.lang.String, org.telegram.tgnet.TLRPC$PhotoSize, java.util.HashMap, boolean, boolean, java.lang.Object):void");
    }

    public final void s0(defpackage.ipa r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.s0(ipa, boolean):void");
    }

    public final void t(vh7 vh7Var, e eVar, int i, int i2) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (eVar.getParentActivity() == null) {
            return;
        }
        if (vh7.o3(vh7Var.k)) {
            TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
            tL_editMessage2.id = vh7.T(vh7Var.i1());
            tL_editMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
            tL_editMessage2.welcome = true;
            tL_editMessage = tL_editMessage2;
        } else {
            a5d a5dVar = new a5d();
            a5dVar.id = vh7Var.i1();
            tL_editMessage = a5dVar;
        }
        tL_editMessage.peer = getMessagesController().n1(vh7.E0(vh7Var.k));
        TLRPC.Message message = vh7Var.k;
        if (message != null && (message.flags & 1073741824) != 0) {
            tL_editMessage.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
            tL_editMessage.flags |= 131072;
        }
        if (i != 0) {
            tL_editMessage.schedule_date = i;
            int i3 = tL_editMessage.flags;
            tL_editMessage.flags = 32768 | i3;
            if (i2 != 0) {
                tL_editMessage.schedule_repeat_period = i2;
                tL_editMessage.flags = i3 | 294912;
            }
        }
        getConnectionsManager().sendRequest(tL_editMessage, new ui8(this, eVar, tL_editMessage, (byte) 13));
    }

    public final void t0(TLRPC.Document document, String str, long j, vh7 vh7Var, vh7 vh7Var2, TL_stories.StoryItem storyItem, gx1 gx1Var, rh7 rh7Var, boolean z, int i, int i2, boolean z2, Object obj, hna hnaVar, long j2, long j3, kk7 kk7Var) {
        u0(document, str, j, null, null, vh7Var, vh7Var2, storyItem, gx1Var, rh7Var, z, i, i2, z2, obj, hnaVar, j2, j3, kk7Var, false);
    }

    public final void u(vh7 vh7Var, r7c r7cVar, ArrayList arrayList, e eVar, boolean z) {
        TL_ephemeral.TL_editMessage tL_editMessage;
        if (vh7Var != null && r7cVar != null && vh7Var.k != null) {
            if (vh7Var.k3() && vh7Var.k.reqId != 0) {
                getConnectionsManager().cancelRequest(vh7Var.k.reqId, true);
                vh7Var.k.reqId = 0;
            }
            if (vh7.o3(vh7Var.k)) {
                TL_ephemeral.TL_editMessage tL_editMessage2 = new TL_ephemeral.TL_editMessage();
                tL_editMessage2.id = vh7.T(vh7Var.i1());
                tL_editMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
                tL_editMessage2.welcome = true;
                tL_editMessage = tL_editMessage2;
            } else {
                a5d a5dVar = new a5d();
                a5dVar.id = vh7Var.i1();
                tL_editMessage = a5dVar;
            }
            a5d a5dVar2 = tL_editMessage;
            a5dVar2.peer = getMessagesController().n1(vh7.E0(vh7Var.k));
            a5dVar2.rich_message = l0(r7cVar, arrayList);
            int i = a5dVar2.flags;
            int i2 = 8388608 | i;
            a5dVar2.flags = i2;
            if (vh7Var.r1) {
                a5dVar2.schedule_date = vh7Var.k.date;
                i2 = 8421376 | i;
                a5dVar2.flags = i2;
            }
            TLRPC.Message message = vh7Var.k;
            if ((message.flags & 1073741824) != 0) {
                a5dVar2.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
                a5dVar2.flags = i2 | 131072;
            }
            message.rich_message = r7cVar;
            message.send_state = 3;
            int sendRequest = getConnectionsManager().sendRequest(a5dVar2, new ok2(this, z, vh7Var, a5dVar2, eVar, (byte) 4));
            TLRPC.Message message2 = vh7Var.k;
            if (message2 != null) {
                message2.reqId = sendRequest;
            }
            getNotificationCenter().k(e38.o0, Long.valueOf(vh7.E0(vh7Var.k)), qz6.s(vh7Var));
        }
    }

    public final void u0(TLRPC.Document document, String str, final long j, final CharSequence charSequence, final sje sjeVar, final vh7 vh7Var, final vh7 vh7Var2, final TL_stories.StoryItem storyItem, final gx1 gx1Var, final rh7 rh7Var, final boolean z, final int i, final int i2, boolean z2, final Object obj, final hna hnaVar, final long j2, final long j3, final kk7 kk7Var, final boolean z3) {
        final TLRPC.Document document2;
        TLRPC.PhotoSize photoSize;
        byte[] bArr;
        if (document != null) {
            HashMap hashMap = null;
            if (dm3.B(j)) {
                if (getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))) == null) {
                    return;
                }
                document2 = new TLRPC.TL_document_layer82();
                document2.id = document.id;
                document2.access_hash = document.access_hash;
                document2.date = document.date;
                document2.mime_type = document.mime_type;
                byte[] bArr2 = document.file_reference;
                document2.file_reference = bArr2;
                if (bArr2 == null) {
                    document2.file_reference = new byte[0];
                }
                document2.size = document.size;
                document2.dc_id = document.dc_id;
                document2.attributes = new ArrayList<>();
                for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        TLRPC.TL_documentAttributeVideo_layer159 tL_documentAttributeVideo_layer159 = new TLRPC.TL_documentAttributeVideo_layer159();
                        tL_documentAttributeVideo_layer159.flags = documentAttribute.flags;
                        tL_documentAttributeVideo_layer159.round_message = documentAttribute.round_message;
                        tL_documentAttributeVideo_layer159.supports_streaming = documentAttribute.supports_streaming;
                        tL_documentAttributeVideo_layer159.duration = documentAttribute.duration;
                        tL_documentAttributeVideo_layer159.w = documentAttribute.w;
                        tL_documentAttributeVideo_layer159.h = documentAttribute.h;
                        document2.attributes.add(tL_documentAttributeVideo_layer159);
                    } else {
                        document2.attributes.add(documentAttribute);
                    }
                }
                if (document2.mime_type == null) {
                    document2.mime_type = "";
                }
                TLRPC.PhotoSize y = hk4.y(document.thumbs, 10, false, null, false);
                if ((y instanceof TLRPC.TL_photoSize) || (y instanceof TLRPC.TL_photoSizeProgressive) || (y instanceof TLRPC.TL_photoStrippedSize)) {
                    hk4.I(this.currentAccount);
                    File M2 = hk4.M(y, null, true, true);
                    if ((y instanceof TLRPC.TL_photoStrippedSize) || M2.exists()) {
                        try {
                            if (y instanceof TLRPC.TL_photoStrippedSize) {
                                photoSize = new TLRPC.TL_photoStrippedSize();
                                bArr = y.bytes;
                            } else {
                                TLRPC.TL_photoCachedSize tL_photoCachedSize = new TLRPC.TL_photoCachedSize();
                                M2.length();
                                byte[] bArr3 = new byte[(int) M2.length()];
                                new RandomAccessFile(M2, "r").readFully(bArr3);
                                photoSize = tL_photoCachedSize;
                                bArr = bArr3;
                            }
                            TLRPC.TL_fileLocation_layer82 tL_fileLocation_layer82 = new TLRPC.TL_fileLocation_layer82();
                            TLRPC.FileLocation fileLocation = y.location;
                            tL_fileLocation_layer82.dc_id = fileLocation.dc_id;
                            tL_fileLocation_layer82.volume_id = fileLocation.volume_id;
                            tL_fileLocation_layer82.local_id = fileLocation.local_id;
                            tL_fileLocation_layer82.secret = fileLocation.secret;
                            photoSize.location = tL_fileLocation_layer82;
                            photoSize.size = y.size;
                            photoSize.w = y.w;
                            photoSize.h = y.h;
                            photoSize.type = y.type;
                            photoSize.bytes = bArr;
                            document2.thumbs.add(photoSize);
                            document2.flags |= 1;
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                }
                if (document2.thumbs.isEmpty()) {
                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                    tL_photoSizeEmpty.type = "s";
                    document2.thumbs.add(tL_photoSizeEmpty);
                }
            } else {
                document2 = document;
            }
            if (vh7.E3(document2, false)) {
                M.b(new Runnable() {
                    @Override
                    public final void run() {
                        String str2;
                        final Bitmap[] bitmapArr = new Bitmap[1];
                        final TLRPC.Document document3 = document2;
                        String q = oz5.b(document3).q(null, null, false);
                        if ("video/mp4".equals(document3.mime_type)) {
                            str2 = ".mp4";
                        } else if ("video/x-matroska".equals(document3.mime_type)) {
                            str2 = ".mkv";
                        } else {
                            str2 = "";
                        }
                        File file = new File(hk4.B(3), kl4.q(q, str2));
                        if (!file.exists()) {
                            file = new File(hk4.B(2), kl4.q(q, str2));
                        }
                        final wpa wpaVar = wpa.this;
                        wpa.v(wpaVar.getAccountInstance(), false, document3, file.getAbsolutePath(), null, 0L, false);
                        final String[] strArr = {wpa.C(wpaVar.getAccountInstance(), hk4.y(document3.thumbs, 320, false, null, false), bitmapArr, true, true)};
                        final long j4 = j;
                        final sje sjeVar2 = sjeVar;
                        final vh7 vh7Var3 = vh7Var;
                        final vh7 vh7Var4 = vh7Var2;
                        final boolean z4 = z;
                        final int i4 = i;
                        final int i5 = i2;
                        final Object obj2 = obj;
                        final rh7 rh7Var2 = rh7Var;
                        final TL_stories.StoryItem storyItem2 = storyItem;
                        final gx1 gx1Var2 = gx1Var;
                        final hna hnaVar2 = hnaVar;
                        final long j5 = j2;
                        final long j6 = j3;
                        final kk7 kk7Var2 = kk7Var;
                        final CharSequence charSequence2 = charSequence;
                        final boolean z5 = z3;
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                sje sjeVar3;
                                Bitmap[] bitmapArr2 = bitmapArr;
                                if (bitmapArr2[0] != null) {
                                    String[] strArr2 = strArr;
                                    if (strArr2[0] != null) {
                                        nz5.z().L(new BitmapDrawable(bitmapArr2[0]), strArr2[0], false);
                                    }
                                }
                                TLRPC.TL_document tL_document = (TLRPC.TL_document) document3;
                                long j7 = j4;
                                String str3 = null;
                                if (dm3.B(j7)) {
                                    sjeVar3 = null;
                                } else {
                                    sjeVar3 = sjeVar2;
                                }
                                upa f = upa.f(tL_document, sjeVar3, null, j7, vh7Var3, vh7Var4, null, null, null, null, z4, i4, i5, 0, obj2, rh7Var2, false);
                                f.H = storyItem2;
                                f.J = gx1Var2;
                                f.K = hnaVar2;
                                f.S = j5;
                                f.T = j6;
                                f.V = kk7Var2;
                                CharSequence charSequence3 = charSequence2;
                                if (charSequence3 != null) {
                                    str3 = charSequence3.toString();
                                }
                                f.b = str3;
                                f.L = z5;
                                wpa.this.q0(f);
                            }
                        });
                    }
                });
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap = new HashMap();
                hashMap.put("query", str);
            }
            upa f = upa.f((TLRPC.TL_document) document2, null, null, j, vh7Var, vh7Var2, null, null, null, hashMap, z, i, i2, 0, obj, rh7Var, z2);
            f.H = storyItem;
            f.J = gx1Var;
            f.K = hnaVar;
            f.S = j2;
            f.T = j3;
            f.V = kk7Var;
            f.L = z3;
            q0(f);
        }
    }

    public final int v0(vh7 vh7Var, ArrayList arrayList, Runnable runnable) {
        byte[] bArr;
        if (vh7Var != null) {
            String str = "poll_" + vh7Var.H1();
            if (!this.r.containsKey(str)) {
                ?? tLMethod = new TLMethod();
                tLMethod.options = new ArrayList<>();
                tLMethod.msg_id = vh7Var.i1();
                tLMethod.peer = getMessagesController().n1(vh7.E0(vh7Var.k));
                if (arrayList != null) {
                    bArr = new byte[arrayList.size()];
                    for (int i = 0; i < arrayList.size(); i++) {
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) arrayList.get(i);
                        if (pollAnswer != null) {
                            tLMethod.options.add(pollAnswer.option);
                            bArr[i] = pollAnswer.option[0];
                        }
                    }
                } else {
                    bArr = new byte[0];
                }
                this.w.put(str, bArr);
                return getConnectionsManager().sendRequest(tLMethod, new rw0(this, vh7Var, str, runnable, (byte) 19));
            }
        }
        return 0;
    }

    public final ipa x(int i, long j) {
        int i2;
        ipa ipaVar = null;
        int i3 = Integer.MIN_VALUE;
        for (Map.Entry entry : this.a.entrySet()) {
            ArrayList arrayList = (ArrayList) entry.getValue();
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ipa ipaVar2 = (ipa) arrayList.get(i4);
                byte b = ipaVar2.e;
                if ((b == 4 || b == 0) && ipaVar2.a == j) {
                    vh7 vh7Var = ipaVar2.m;
                    if (vh7Var != null) {
                        i2 = vh7Var.i1();
                    } else {
                        ArrayList arrayList2 = ipaVar2.x;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            i2 = ((vh7) w50.g(1, ipaVar2.x)).i1();
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 != 0 && i2 > i && ipaVar == null && i3 < i2) {
                        ipaVar = ipaVar2;
                        i3 = i2;
                    }
                }
            }
        }
        return ipaVar;
    }

    public final void y0(defpackage.vh7 r28, org.telegram.tgnet.TLRPC.Message r29, int r30, java.util.List r31, boolean r32, int r33, java.util.HashMap r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.y0(vh7, org.telegram.tgnet.TLRPC$Message, int, java.util.List, boolean, int, java.util.HashMap):void");
    }

    public final TLRPC.TL_photo z(String str, Uri uri, boolean z) {
        TLRPC.PhotoSize X;
        Bitmap H = nz5.H(str, uri, an.b1(z), an.b1(z), true);
        if (H == null) {
            H = nz5.H(str, uri, 800.0f, 800.0f, true);
        }
        Bitmap bitmap = H;
        ArrayList<TLRPC.PhotoSize> arrayList = new ArrayList<>();
        TLRPC.PhotoSize V = nz5.V(bitmap, 90.0f, 90.0f, 55, true);
        if (V != null) {
            arrayList.add(V);
        }
        if (z) {
            X = nz5.X(null, bitmap, Bitmap.CompressFormat.JPEG, an.b1(z), an.b1(z), 99, false, 101, 101, false);
        } else {
            X = nz5.X(null, bitmap, Bitmap.CompressFormat.JPEG, an.b1(z), an.b1(z), 80, false, 101, 101, false);
        }
        if (X != null) {
            arrayList.add(X);
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        getUserConfig().u(false);
        TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
        tL_photo.date = getConnectionsManager().getCurrentTime();
        tL_photo.sizes = arrayList;
        tL_photo.file_reference = new byte[0];
        return tL_photo;
    }

    public final void z0(ipa ipaVar, TLRPC.InputMedia inputMedia, TLRPC.InputEncryptedFile inputEncryptedFile, String str) {
        int i = e38.Y1;
        if (inputMedia != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.media = inputMedia;
            TLMethod tLMethod2 = ipaVar.c;
            if (tLMethod2 instanceof abd) {
                abd abdVar = (abd) tLMethod2;
                tLMethod.peer = abdVar.peer;
                int i2 = 0;
                while (true) {
                    if (i2 >= abdVar.multi_media.size()) {
                        break;
                    } else if (abdVar.multi_media.get(i2).media == inputMedia) {
                        e0((TLRPC.Message) ipaVar.z.get(i2), ipaVar.H);
                        getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                        break;
                    } else {
                        i2++;
                    }
                }
            } else {
                if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                    TLRPC.InputMedia inputMedia2 = tL_messages_sendMedia.media;
                    if (inputMedia2 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tLMethod.peer = tL_messages_sendMedia.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = (TLRPC.TL_inputMediaPaidMedia) inputMedia2;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= tL_inputMediaPaidMedia.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia.extended_media.get(i3) == inputMedia) {
                                e0((TLRPC.Message) ipaVar.z.get(i3), ipaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i3++;
                            }
                        }
                    } else {
                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                        TLRPC.InputMedia inputMedia3 = tL_messages_sendMedia2.media;
                        if (inputMedia3 instanceof TLRPC.TL_inputMediaPoll) {
                            tLMethod.peer = tL_messages_sendMedia2.peer;
                            int a = ey8.a((TLRPC.TL_inputMediaPoll) inputMedia3, inputMedia);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= ipaVar.C.size()) {
                                    break;
                                } else if (((Integer) ipaVar.C.get(i4)).intValue() == a) {
                                    e0((TLRPC.Message) ipaVar.z.get(i4), ipaVar.H);
                                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                    break;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                if (tLMethod2 instanceof y1d) {
                    y1d y1dVar = (y1d) tLMethod2;
                    TLRPC.InputMedia inputMedia4 = y1dVar.media;
                    if (inputMedia4 instanceof TLRPC.TL_inputMediaPaidMedia) {
                        tLMethod.peer = y1dVar.peer;
                        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia2 = (TLRPC.TL_inputMediaPaidMedia) inputMedia4;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= tL_inputMediaPaidMedia2.extended_media.size()) {
                                break;
                            } else if (tL_inputMediaPaidMedia2.extended_media.get(i5) == inputMedia) {
                                e0((TLRPC.Message) ipaVar.z.get(i5), ipaVar.H);
                                getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        y1d y1dVar2 = (y1d) tLMethod2;
                        TLRPC.InputMedia inputMedia5 = y1dVar2.media;
                        if (inputMedia5 instanceof TLRPC.TL_inputMediaPoll) {
                            tLMethod.peer = y1dVar2.peer;
                            int a2 = ey8.a((TLRPC.TL_inputMediaPoll) inputMedia5, inputMedia);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= ipaVar.C.size()) {
                                    break;
                                } else if (((Integer) ipaVar.C.get(i6)).intValue() == a2) {
                                    e0((TLRPC.Message) ipaVar.z.get(i6), ipaVar.H);
                                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                                    break;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                }
            }
            getConnectionsManager().sendRequest(tLMethod, new koa(this, inputMedia, ipaVar, (byte) 0));
        } else if (inputEncryptedFile != null) {
            TLRPC.TL_messages_sendEncryptedMultiMedia tL_messages_sendEncryptedMultiMedia = (TLRPC.TL_messages_sendEncryptedMultiMedia) ipaVar.d;
            int i7 = 0;
            while (true) {
                if (i7 >= tL_messages_sendEncryptedMultiMedia.files.size()) {
                    break;
                } else if (tL_messages_sendEncryptedMultiMedia.files.get(i7) == inputEncryptedFile) {
                    e0((TLRPC.Message) ipaVar.z.get(i7), ipaVar.H);
                    getNotificationCenter().k(i, str, -1L, -1L, Boolean.FALSE);
                    break;
                } else {
                    i7++;
                }
            }
            s0(ipaVar, false);
        }
    }
}
