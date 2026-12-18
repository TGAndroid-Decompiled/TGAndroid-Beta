package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;
public final class xac implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public xac(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        long j;
        byte b;
        hmd hmdVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ((yac) this.c).b((short[]) this.d, this.b);
                return;
            case 1:
                ecc eccVar = (ecc) this.c;
                int i = this.b;
                zw1 zw1Var = ((kn1) this.d).b;
                int i2 = zw1.Td;
                zw1Var.Xa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                eccVar.b(z);
                return;
            case 2:
                ug7 ug7Var = (ug7) this.c;
                ve2 ve2Var = (ve2) this.d;
                int i3 = this.b;
                HashMap hashMap = nlc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(nlc.v(ug7Var)));
                }
                if (ve2Var != null) {
                    ve2Var.Y(3);
                }
                v18.f(i3).k(118, ug7Var);
                v18.f(i3).k(122, new Object[0]);
                return;
            case 3:
                luc lucVar = (luc) this.c;
                int i4 = this.b;
                lucVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(lucVar.a).cancelRequest(i4, true);
                return;
            case 4:
                jz1 jz1Var = (jz1) this.c;
                String str = (String) this.d;
                int i5 = this.b;
                jz1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    pj4.g(e, true);
                    j = 0;
                }
                cm.f3(new zj7(jz1Var, i5, mediaMetadataRetriever, j));
                return;
            case 5:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc((byte) 0), new o((kad) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 6:
                Context context = (Context) this.c;
                int i6 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = ep7.s1(i6).q4.Q1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = y40.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    l21.w(context, l.toString(), false);
                    return;
                }
                return;
            case 7:
                xbd xbdVar = (xbd) this.c;
                int i7 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (xbdVar.f0 == i7) {
                    xbdVar.i(bitmapArr);
                    xbdVar.a.run();
                    return;
                }
                return;
            case 8:
                int i8 = this.b;
                igd igdVar = (igd) this.d;
                int i9 = i8 + 1;
                ArrayList arrayList = ((ced) this.c).w;
                if (i9 < arrayList.size()) {
                    ((igd) arrayList.get(i9)).a.requestFocus();
                    return;
                } else {
                    cm.w1(igdVar);
                    return;
                }
            case 9:
                int i10 = this.b;
                igd igdVar2 = (igd) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList2 = ((bgd) this.c).d;
                if (i11 < arrayList2.size()) {
                    ((igd) arrayList2.get(i11)).a.requestFocus();
                    return;
                } else {
                    cm.w1(igdVar2);
                    return;
                }
            case 10:
                int i12 = this.b;
                String str4 = (String) this.c;
                yvc yvcVar = (yvc) this.d;
                vgd[] vgdVarArr = vgd.f;
                vgd vgdVar = vgdVarArr[i12];
                if (vgdVar == null) {
                    vgdVar = new vgd(i12);
                    vgdVarArr[i12] = vgdVar;
                }
                vgdVar.d(str4, true, null, null, yvcVar);
                return;
            case 11:
                ohd ohdVar = (ohd) this.c;
                int i13 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = ohdVar.e;
                WallpapersListActivity wallpapersListActivity = ohdVar.I;
                ArrayList arrayList3 = ohdVar.d;
                if (i13 == ohdVar.w) {
                    ohdVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        ohdVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i14);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = kj4.x(photo.sizes, cm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = kj4.x(botInlineResult.photo.sizes, 320, false, null, false);
                                    if (x != null) {
                                        obj.E = x.w;
                                        obj.F = x.h;
                                        obj.L = x;
                                        obj.K = botInlineResult.photo;
                                        obj.G = x.size;
                                        obj.M = x2;
                                        obj.B = botInlineResult.id;
                                        obj.H = false;
                                        arrayList3.add(obj);
                                        hashMap2.put(obj.B, obj);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                obj.E = documentAttribute.w;
                                                obj.F = documentAttribute.h;
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        obj.D = webDocument.url;
                                    } else {
                                        obj.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    obj.C = webDocument2.url;
                                    obj.G = webDocument2.size;
                                    obj.B = botInlineResult.id;
                                    obj.H = false;
                                    arrayList3.add(obj);
                                    hashMap2.put(obj.B, obj);
                                }
                            }
                        }
                        ohdVar.f = (size == arrayList3.size() || ohdVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i16 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i16 != 0) {
                            ohdVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
                        }
                        wallpapersListActivity.L.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.R)) - ceil);
                    }
                    wallpapersListActivity.O.c();
                    return;
                }
                return;
            default:
                z zVar = (z) this.c;
                int i17 = this.b;
                String str5 = (String) this.d;
                if (!zVar.A && (hmdVar = zVar.R) != null) {
                    if (i17 == 13) {
                        if (hmdVar.d != null && !TextUtils.isEmpty(str5)) {
                            cm.g(str5);
                            if (cm.F3()) {
                                eVar = LaunchActivity.S();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str5.length() > 80) {
                                    str5 = str5.substring(0, 80).concat("…");
                                }
                                d51.b0(eVar).Q(2131623994, 36, on6.a0(null, null, 2131742285, str5)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str5);
                    if (hmdVar.z != equals) {
                        hmdVar.z = equals;
                        wld wldVar = hmdVar.d;
                        if (wldVar != null) {
                            wldVar.getClass();
                            amd.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public xac(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public xac(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
