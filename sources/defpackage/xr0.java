package defpackage;

import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class xr0 implements yjf {
    public final byte a;
    public final int b;
    public final Object c;

    public xr0(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        float f;
        byte b = this.a;
        s8d s8dVar = null;
        String str = null;
        s8dVar = null;
        s8dVar = null;
        int i = 0;
        boolean z2 = false;
        int i2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                s8d s8dVar2 = (s8d) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null && !arrayList.isEmpty()) {
                    gg7 w1 = gg7.w1(i2);
                    ?? tLMethod = new TLMethod();
                    tLMethod.users = new ArrayList<>();
                    tLMethod.bot = w1.u1(s8dVar2);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        tLMethod.users.add(w1.u1((s8d) obj3));
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ym(iif.r(s8dVar2), arrayList));
                    return;
                }
                return;
            case 1:
                x42 x42Var = (x42) obj2;
                x42Var.getClass();
                mfc mfcVar = new mfc();
                ?? tLObject = new TLObject();
                mfcVar.geo = tLObject;
                tLObject.lat = pm.c0(x42Var.C0.getLatitude());
                mfcVar.geo._long = pm.c0(x42Var.C0.getLongitude());
                mfcVar.period = i2;
                x42Var.I0.c(mfcVar, x42Var.J0, true, 0, ((Long) obj).longValue());
                x42Var.d.V(true);
                return;
            case 2:
                dn7 dn7Var = (dn7) obj2;
                View view = (View) obj;
                za zaVar = dn7Var.b;
                if (view instanceof cn7) {
                    zaVar.getClass();
                    int U = RecyclerView.U(view);
                    aff G = zaVar.j3.G(U);
                    if (G != null) {
                        cn7 cn7Var = (cn7) view;
                        cn7Var.setPosition(dn7Var.c(U));
                        if (i2 == G.d) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cn7Var.b(z, true);
                        view.setPressed(false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ur8 ur8Var = (ur8) obj2;
                int[] iArr = (int[]) obj;
                bbb bbbVar = ur8Var.d;
                int i3 = iArr[0];
                ur8Var.b0 = i3;
                bbbVar.A0 = i3;
                int i4 = iArr[1];
                ur8Var.c0 = i4;
                bbbVar.B0 = i4;
                ur8Var.a0.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i2, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                ur8Var.invalidate();
                xlf xlfVar = ur8Var.n;
                if (xlfVar != null) {
                    int i5 = ur8Var.b0;
                    int i6 = ur8Var.c0;
                    ci4 ci4Var = xlfVar.b;
                    if (ci4Var == null) {
                        xlfVar.n = i5;
                        xlfVar.r = i6;
                    } else {
                        ci4Var.f(i5, i6);
                    }
                }
                ge8 ge8Var = ur8Var.s;
                if (ge8Var != null) {
                    int i7 = ur8Var.b0;
                    int i8 = ur8Var.c0;
                    ci4 ci4Var2 = ge8Var.p0;
                    if (ci4Var2 != null) {
                        ci4Var2.f(i7, i8);
                        return;
                    }
                    ge8Var.N0 = i7;
                    ge8Var.O0 = i8;
                    return;
                }
                return;
            case 4:
                y59 y59Var = (y59) ((po8) obj2).b;
                y59Var.l0();
                c69.f(y59.k0(y59Var)).k(i2, (String) obj);
                return;
            case 5:
                vff vffVar = (vff) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                vffVar.getClass();
                if (LaunchActivity.K1) {
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        LinearLayout linearLayout = new LinearLayout(vffVar.getContext());
                        linearLayout.setOrientation(1);
                        ?? imageView = new ImageView(vffVar.getContext());
                        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        imageView.f(2131624066, 50, 50, null);
                        imageView.d();
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int M = pm.M(80.0f);
                        int i9 = ave.C6;
                        ShapeDrawable I = ave.I(M, ave.v0(null, i9, false));
                        xve M2 = bwe.M(i9);
                        imageView.setBackground(I);
                        bwe.j(imageView, I, M2, null, null);
                        linearLayout.addView((View) imageView, g2i.t(80, 80, 17, 0, 14, 0, 0));
                        TextView textView = new TextView(vffVar.getContext());
                        textView.setTypeface(pm.o());
                        textView.setTextSize(1, 20.0f);
                        textView.setGravity(17);
                        textView.setText(rf6.G(arrayList2.size(), "UnconfirmedAuthDeniedTitle", new Object[0]));
                        bwe.X(textView, ave.d5, null);
                        linearLayout.addView(textView, g2i.k(28.0f, 14.0f, 28.0f, 0.0f, -1, -2));
                        TextView textView2 = new TextView(vffVar.getContext());
                        textView2.setTextSize(1, 14.0f);
                        textView2.setGravity(17);
                        if (arrayList2.size() == 1) {
                            textView2.setText(rf6.a0(null, null, 2131743318, vff.a((sff) arrayList2.get(0))));
                        } else {
                            String str2 = "\n";
                            for (int i10 = 0; i10 < Math.min(arrayList2.size(), 10); i10++) {
                                StringBuilder l = c50.l(str2, "• ");
                                l.append(vff.a((sff) arrayList2.get(i10)));
                                l.append("\n");
                                str2 = l.toString();
                            }
                            textView2.setText(rf6.a0(null, null, 2131743319, str2));
                        }
                        bwe.X(textView2, ave.d5, null);
                        linearLayout.addView(textView2, g2i.k(40.0f, 9.0f, 40.0f, 0.0f, -1, -2));
                        FrameLayout frameLayout = new FrameLayout(vffVar.getContext());
                        frameLayout.setPadding(pm.M(24.0f), pm.M(10.0f), pm.M(24.0f), pm.M(10.0f));
                        int M3 = pm.M(12.0f);
                        int i11 = ave.k7;
                        int v0 = ave.v0(null, i11, false);
                        float f2 = 0.15f;
                        if (ave.I.o()) {
                            f = 0.2f;
                        } else {
                            f = 0.15f;
                        }
                        Drawable Z = ave.Z(M3, ave.q1(f, v0));
                        if (ave.I.o()) {
                            f2 = 0.2f;
                        }
                        xve K = bwe.K(f2, i11);
                        frameLayout.setBackground(Z);
                        bwe.j(frameLayout, Z, K, null, null);
                        TextView textView3 = new TextView(vffVar.getContext());
                        textView3.setTypeface(pm.o());
                        textView3.setTextSize(1, 14.0f);
                        textView3.setGravity(17);
                        qp8.y(textView3, i11, null, null, 2131743314);
                        frameLayout.addView(textView3, g2i.e(-1, -1, 119));
                        linearLayout.addView(frameLayout, g2i.k(14.0f, 19.0f, 14.0f, 0.0f, -1, -2));
                        k61 k61Var = new k61(null, vffVar.getContext(), true);
                        k61Var.setRoundRadius(24);
                        u8i.b(k61Var, 0.02f, 1.5f);
                        k61Var.i(rf6.M0(2131749190, null), false, true);
                        linearLayout.addView(k61Var, g2i.k(14.0f, 20.0f, 14.0f, 4.0f, -1, 48));
                        sy0 g = dd8.g(1, null, vffVar.getContext(), false);
                        g.Q = linearLayout;
                        g.show();
                        g.e0 = false;
                        g.f0 = false;
                        fy0 fy0Var = new fy0(g, (byte) 5);
                        pm.r(k61Var.N);
                        k61Var.setCountFilled(false);
                        k61Var.M = 5;
                        k61Var.c(5, false);
                        k61Var.setShowZero(false);
                        p11 p11Var = new p11(k61Var, fy0Var, (byte) 5);
                        k61Var.N = p11Var;
                        pm.i3(p11Var, 1000L);
                        k61Var.setOnClickListener(new kpe(k61Var, g, (byte) 8));
                    } else {
                        loa.v(null, 2131743292, new j41(w21.a(vffVar.getContext()), null), null);
                    }
                }
                vffVar.e.a(false, true);
                gg7.w1(i2).V1().a();
                return;
            case 6:
                yjf yjfVar = (yjf) obj2;
                Long l2 = (Long) obj;
                if (l2 != null && l2.longValue() > 0 && l2.longValue() != Long.MAX_VALUE) {
                    s8dVar = gg7.w1(i2).b2(l2);
                }
                yjfVar.a(s8dVar);
                return;
            default:
                m3g m3gVar = (m3g) obj2;
                String str3 = (String) obj;
                if (!m3gVar.r && i2 == m3gVar.N) {
                    m3gVar.I = 0;
                    m3gVar.P = false;
                    if (WalletEngine2.isValidRecipientAddress(str3)) {
                        str = WalletEngine2.toUserFriendlyAddress(str3);
                    }
                    m3gVar.y = str;
                    k61 k61Var2 = m3gVar.d0;
                    if (k61Var2 != null) {
                        if (str != null) {
                            z2 = true;
                        }
                        k61Var2.setEnabled(z2);
                    }
                    m3gVar.a.j3.O(true);
                    return;
                }
                return;
        }
    }

    public xr0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
