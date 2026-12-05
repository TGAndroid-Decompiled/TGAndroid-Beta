package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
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
public final class yic implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public yic(int i, exc excVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = excVar;
        this.d = cVar;
    }

    @Override
    public final void run() {
        byte b;
        z8d z8dVar;
        e eVar;
        boolean z = false;
        switch (this.a) {
            case 0:
                ajc ajcVar = (ajc) this.c;
                int i = this.b;
                ajcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(ajcVar.a).cancelRequest(i, true);
                return;
            case 1:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new qc((byte) 0), new p((exc) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 2:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = kh7.s1(i2).n4.R1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = a10.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    l11.w(context, l.toString(), false);
                    return;
                }
                return;
            case 3:
                ryc rycVar = (ryc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (rycVar.f0 == i3) {
                    rycVar.i(bitmapArr);
                    rycVar.a.run();
                    return;
                }
                return;
            case 4:
                int i4 = this.b;
                b3d b3dVar = (b3d) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = ((w0d) this.c).w;
                if (i5 < arrayList.size()) {
                    ((b3d) arrayList.get(i5)).a.requestFocus();
                    return;
                } else {
                    pl.v1(b3dVar);
                    return;
                }
            case 5:
                int i6 = this.b;
                b3d b3dVar2 = (b3d) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = ((u2d) this.c).d;
                if (i7 < arrayList2.size()) {
                    ((b3d) arrayList2.get(i7)).a.requestFocus();
                    return;
                } else {
                    pl.v1(b3dVar2);
                    return;
                }
            case 6:
                int i8 = this.b;
                String str3 = (String) this.d;
                fkc fkcVar = (fkc) this.c;
                o3d[] o3dVarArr = o3d.f;
                o3d o3dVar = o3dVarArr[i8];
                if (o3dVar == null) {
                    o3dVar = new o3d(i8);
                    o3dVarArr[i8] = o3dVar;
                }
                o3dVar.d(str3, true, null, null, fkcVar);
                return;
            case 7:
                h4d h4dVar = (h4d) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = h4dVar.e;
                WallpapersListActivity wallpapersListActivity = h4dVar.F;
                ArrayList arrayList3 = h4dVar.d;
                if (i9 == h4dVar.w) {
                    h4dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        h4dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = ze4.x(photo.sizes, pl.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = ze4.x(botInlineResult.photo.sizes, 320, false, null, false);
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
                                        hashMap.put(obj.B, obj);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i11);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                obj.E = documentAttribute.w;
                                                obj.F = documentAttribute.h;
                                            } else {
                                                i11++;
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
                                    hashMap.put(obj.B, obj);
                                }
                            }
                        }
                        h4dVar.f = (size == arrayList3.size() || h4dVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i12 != 0) {
                            h4dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    return;
                }
                return;
            default:
                z zVar = (z) this.c;
                int i13 = this.b;
                String str4 = (String) this.d;
                if (!zVar.A && (z8dVar = zVar.R) != null) {
                    if (i13 == 13) {
                        if (z8dVar.d != null && !TextUtils.isEmpty(str4)) {
                            pl.g(str4);
                            if (pl.E3()) {
                                eVar = LaunchActivity.S();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str4.length() > 80) {
                                    str4 = str4.substring(0, 80).concat("…");
                                }
                                c41.b0(eVar).Q(2131623994, 36, ag6.a0(null, null, 2131742365, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (z8dVar.z != equals) {
                        z8dVar.z = equals;
                        fcf fcfVar = z8dVar.d;
                        if (fcfVar != null) {
                            fcfVar.getClass();
                            t8d.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public yic(int i, String str, fkc fkcVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = fkcVar;
    }

    public yic(ajc ajcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = ajcVar;
        this.d = str;
        this.b = i;
    }

    public yic(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
