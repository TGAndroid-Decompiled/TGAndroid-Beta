package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class x6b implements fkc {
    public final byte a;
    public final Object b;

    public x6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        boolean z;
        long duration;
        float f;
        float f2;
        hhc hhcVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                z6b z6bVar = (z6b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                hhc hhcVar2 = (hhc) obj2;
                boolean z2 = z6bVar.e;
                int i4 = z6bVar.d;
                long j = z6bVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = z6bVar.c;
                if (i5 != 0) {
                    ou0 g = ou0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = u6b.b;
                        yfc L = yfc.L(u6b.class);
                        L.H = (TL_stars.StarsTransaction) obj4;
                        L.r = true;
                        arrayList2.add(L);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        arrayList2.add(yfc.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                x4b v = x4b.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && y55.c(i6)) {
                    if (z6bVar.n == null) {
                        z6bVar.n = new cac();
                    }
                    z6bVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    cac cacVar = z6bVar.n;
                    x55 x55Var = y55.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = cacVar.a;
                    HashSet hashSet2 = cacVar.a;
                    HashMap hashMap = cacVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    cacVar.b(4, new ArrayList(hashSet2));
                    if (x55Var == null || x55Var.g != null) {
                        str = "earnings:";
                    } else if (System.currentTimeMillis() - x55Var.e > 600000 || i4 == 1) {
                        str = "earnings:";
                    } else {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        str = "earnings:";
                        wallettransaction.id = str + x55Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = x55Var.c;
                        wallettransaction.date = x55Var.d;
                        wallettransaction.peer = new z9c(y);
                        arrayList2.add(bac.i(wallettransaction, cacVar));
                    }
                    HashSet e = y55.e(i6);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList4.get(i8);
                        i8++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj5;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e.contains(str3) || (x55Var != null && starsTransaction.id.equals(x55Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str);
                            if (x55Var != null) {
                                arrayList = arrayList4;
                                if (starsTransaction.id.equals(x55Var.g)) {
                                    str2 = x55Var.b;
                                    sb.append(str2);
                                    wallettransaction2.id = sb.toString();
                                    if (!starsTransaction.pending && !starsTransaction.failed) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    wallettransaction2.pending = z;
                                    wallettransaction2.failed = starsTransaction.failed;
                                    i2 = i4;
                                    wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                    wallettransaction2.date = starsTransaction.date;
                                    wallettransaction2.peer = new z9c(y);
                                    arrayList2.add(bac.i(wallettransaction2, cacVar));
                                }
                            } else {
                                arrayList = arrayList4;
                            }
                            str2 = starsTransaction.id;
                            sb.append(str2);
                            wallettransaction2.id = sb.toString();
                            if (!starsTransaction.pending) {
                            }
                            z = false;
                            wallettransaction2.pending = z;
                            wallettransaction2.failed = starsTransaction.failed;
                            i2 = i4;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new z9c(y);
                            arrayList2.add(bac.i(wallettransaction2, cacVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = u6b.b;
                            yfc L2 = yfc.L(u6b.class);
                            L2.H = starsTransaction;
                            L2.r = false;
                            arrayList2.add(L2);
                        }
                        arrayList4 = arrayList;
                        i4 = i2;
                    }
                    i = i4;
                } else {
                    i = i4;
                    ArrayList arrayList5 = arrayListArr[i];
                    int size3 = arrayList5.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj6 = arrayList5.get(i10);
                        i10++;
                        int i11 = u6b.b;
                        yfc L3 = yfc.L(u6b.class);
                        L3.H = (TL_stars.StarsTransaction) obj6;
                        L3.r = false;
                        arrayList2.add(L3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(yfc.q(arrayList2.size(), 7));
                    arrayList2.add(yfc.q(arrayList2.size(), 7));
                    arrayList2.add(yfc.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                icb icbVar = (icb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                icbVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = yw6.b0(icbVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(uic.t0).sendRequest(tL_stickers_renameStickerSet, new bi1((mkc) obj2, (byte) 3));
                return;
            case 2:
                jgb jgbVar = (jgb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                hhc hhcVar3 = (hhc) obj2;
                if (jgbVar.Y1 || jgbVar.X1 != null) {
                    TLRPC.WebPage webPage = jgbVar.X1;
                    egb egbVar = new egb(jgbVar, (byte) 0);
                    int i12 = hgb.b;
                    yfc L4 = yfc.L(hgb.class);
                    L4.H = webPage;
                    L4.E = egbVar;
                    arrayList6.add(L4);
                }
                arrayList6.add(yfc.k(jgbVar.P1));
                arrayList6.add(yfc.C(1, null));
                yfc i13 = yfc.i(2, fg6.M0(2131744233, null));
                i13.M(jgbVar.d2);
                arrayList6.add(i13);
                if (jgbVar.d2) {
                    arrayList6.add(yfc.k(jgbVar.Q1));
                }
                arrayList6.add(yfc.C(3, null));
                arrayList6.add(yfc.k(jgbVar.R1));
                return;
            case 3:
                kjb kjbVar = (kjb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (kjbVar.Y0.getDuration() < 100) {
                    duration = kjbVar.L1.h0;
                } else {
                    duration = kjbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                ufb ufbVar = kjbVar.L1;
                float f4 = ufbVar.a0;
                float f5 = ufbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                zib zibVar = kjbVar.Y0;
                long j3 = (f5 * f7) + ((float) j2);
                kjbVar.N1 = j3;
                zibVar.m(j3);
                oib oibVar = kjbVar.w1;
                if (oibVar != null) {
                    oibVar.setCoverTime(kjbVar.N1);
                }
                ufb ufbVar2 = kjbVar.L1;
                if (ufbVar2 != null && ufbVar2.g) {
                    ufbVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((smb) obj3).Z((ArrayList) obj, (hhc) obj2);
                return;
            case 5:
                ((kpb) obj3).D0((ArrayList) obj, (hhc) obj2);
                return;
            case 6:
                jpb jpbVar = (jpb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                hhc hhcVar4 = (hhc) obj2;
                arrayList7.add(yfc.k(jpbVar.P1));
                arrayList7.add(yfc.k(jpbVar.Q1));
                return;
            case 7:
                ((xzb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((p0c) obj3).Z((ArrayList) obj, (hhc) obj2);
                return;
            case 9:
                f1c f1cVar = (f1c) obj3;
                m35 m35Var = f1cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                f1cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                f1cVar.w = paint;
                Bitmap bitmap2 = f1cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                f1cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (svb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                ul.i(colorMatrix, f);
                if (svb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                ul.h(colorMatrix, f2);
                f1cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                f1cVar.x = new Matrix();
                m35Var.b(bitmap);
                yl0.d(m35Var, f1cVar.b);
                f1cVar.G.d();
                return;
            case 10:
                jbc jbcVar = (jbc) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                tac tacVar = jbcVar.u1;
                ibc ibcVar = jbcVar.D1;
                if (str4 != null) {
                    jbcVar.K1 = false;
                    jbcVar.v1.setText(jbcVar.I0(str4));
                    ibcVar.D(tacVar);
                    return;
                } else if (!jbcVar.I) {
                    int i14 = 2131743543;
                    if (jbcVar.K1) {
                        jbcVar.dismiss();
                        yt7 e2 = yt7.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743544;
                        }
                        e2.k(298, 1, fg6.M0(i14, null));
                        return;
                    }
                    h41 h41Var = new h41((FrameLayout) jbcVar.b, jbcVar.H0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743544;
                    }
                    pvb.x(null, i14, h41Var, null);
                    ebc ebcVar = jbcVar.s1.e;
                    String str5 = jbcVar.r1;
                    jbcVar.q1 = str5;
                    ebcVar.setText(jbc.F0(str5, null, null, false));
                    ibcVar.D(tacVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((jhc) obj3).Z((ArrayList) obj, (hhc) obj2);
                return;
            case 12:
                wyc wycVar = (wyc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    wycVar.a1 = true;
                    wycVar.b1 = password.has_password;
                    ya yaVar = wycVar.a;
                    if (yaVar != null && (hhcVar = yaVar.h3) != null) {
                        hhcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                lxc lxcVar = (lxc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    lxcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        q11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                lxcVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 15:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((m2d) obj3).h = false;
                return;
            default:
                ((do3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
