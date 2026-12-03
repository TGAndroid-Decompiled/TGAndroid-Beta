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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class z9b implements iic {
    public final byte a;
    public final Object b;

    public z9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        long duration;
        float f;
        float f2;
        kfc kfcVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                mab mabVar = (mab) obj3;
                CharSequence charSequence = (CharSequence) obj;
                mabVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = gw6.b0(mabVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(xgc.t0).sendRequest(tL_stickers_renameStickerSet, new vh1((pic) obj2, (byte) 3));
                return;
            case 1:
                leb lebVar = (leb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar2 = (kfc) obj2;
                if (lebVar.Y1 || lebVar.X1 != null) {
                    TLRPC.WebPage webPage = lebVar.X1;
                    feb febVar = new feb(lebVar, (byte) 0);
                    int i = jeb.b;
                    bec L = bec.L(jeb.class);
                    L.H = webPage;
                    L.E = febVar;
                    arrayList.add(L);
                }
                arrayList.add(bec.k(lebVar.P1));
                arrayList.add(bec.C(1, null));
                bec i2 = bec.i(2, of6.M0(2131744277, null));
                i2.M(lebVar.d2);
                arrayList.add(i2);
                if (lebVar.d2) {
                    arrayList.add(bec.k(lebVar.Q1));
                }
                arrayList.add(bec.C(3, null));
                arrayList.add(bec.k(lebVar.R1));
                return;
            case 2:
                nhb nhbVar = (nhb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (nhbVar.Y0.getDuration() < 100) {
                    duration = nhbVar.L1.h0;
                } else {
                    duration = nhbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                vdb vdbVar = nhbVar.L1;
                float f4 = vdbVar.a0;
                float f5 = vdbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j = f6 * f7;
                chb chbVar = nhbVar.Y0;
                long j2 = (f5 * f7) + ((float) j);
                nhbVar.N1 = j2;
                chbVar.m(j2);
                rgb rgbVar = nhbVar.w1;
                if (rgbVar != null) {
                    rgbVar.setCoverTime(nhbVar.N1);
                }
                vdb vdbVar2 = nhbVar.L1;
                if (vdbVar2 != null && vdbVar2.g) {
                    vdbVar2.j = true;
                    return;
                }
                return;
            case 3:
                ((wkb) obj3).Z((ArrayList) obj, (kfc) obj2);
                return;
            case 4:
                ((onb) obj3).D0((ArrayList) obj, (kfc) obj2);
                return;
            case 5:
                nnb nnbVar = (nnb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                kfc kfcVar3 = (kfc) obj2;
                arrayList2.add(bec.k(nnbVar.P1));
                arrayList2.add(bec.k(nnbVar.Q1));
                return;
            case 6:
                ((zxb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 7:
                ((syb) obj3).Z((ArrayList) obj, (kfc) obj2);
                return;
            case 8:
                izb izbVar = (izb) obj3;
                w25 w25Var = izbVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                izbVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                izbVar.w = paint;
                Bitmap bitmap2 = izbVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                izbVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (wtb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                ol.i(colorMatrix, f);
                if (wtb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                ol.h(colorMatrix, f2);
                izbVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                izbVar.x = new Matrix();
                w25Var.a(bitmap);
                rl0.d(w25Var, izbVar.b);
                izbVar.G.d();
                return;
            case 9:
                o9c o9cVar = (o9c) obj3;
                String str = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                y8c y8cVar = o9cVar.u1;
                n9c n9cVar = o9cVar.D1;
                if (str != null) {
                    o9cVar.K1 = false;
                    o9cVar.v1.setText(o9cVar.H0(str));
                    n9cVar.D(y8cVar);
                    return;
                } else if (!o9cVar.I) {
                    int i3 = 2131743587;
                    if (o9cVar.K1) {
                        o9cVar.dismiss();
                        ds7 e = ds7.e();
                        if (bool2.booleanValue()) {
                            i3 = 2131743588;
                        }
                        e.k(296, 1, of6.M0(i3, null));
                        return;
                    }
                    b41 b41Var = new b41((FrameLayout) o9cVar.b, o9cVar.H0);
                    if (bool2.booleanValue()) {
                        i3 = 2131743588;
                    }
                    ttb.x(null, i3, b41Var, null);
                    j9c j9cVar = o9cVar.s1.e;
                    String str2 = o9cVar.r1;
                    o9cVar.q1 = str2;
                    j9cVar.setText(o9c.E0(str2, null, null));
                    n9cVar.D(y8cVar);
                    return;
                } else {
                    return;
                }
            case 10:
                ((mfc) obj3).Z((ArrayList) obj, (kfc) obj2);
                return;
            case 11:
                xwc xwcVar = (xwc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    xwcVar.a1 = true;
                    xwcVar.b1 = password.has_password;
                    wa waVar = xwcVar.a;
                    if (waVar != null && (kfcVar = waVar.g3) != null) {
                        kfcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                nvc nvcVar = (nvc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    nvcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        k11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                nvcVar.a((tL_error2 == null || (r9 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                String str3 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((r0d) obj3).h = false;
                return;
            default:
                ((xn3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
