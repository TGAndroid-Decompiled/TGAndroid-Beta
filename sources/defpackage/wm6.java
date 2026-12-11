package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wm6 extends hva {
    public final ImageView a;
    public final l61 b;
    public final s94[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final nn6 w;

    public wm6(nn6 nn6Var, Context context) {
        super(context);
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        ewb ewbVar4;
        this.w = nn6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, am.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, b1f.o(-1, 200));
        xb xbVar = new xb(context, (byte) 4);
        frameLayout.addView(xbVar, b1f.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = jwb.G6;
        ewbVar = ((e) nn6Var).resourceProvider;
        hxb.s(imageView, i, ewbVar, PorterDuff.Mode.SRC_IN);
        int i2 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.x0(null, i2, false), 1, -1);
        dxb M = hxb.M(i2);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, b1f.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        pb4 pb4Var = new pb4(context, 1, 1, (byte) 2);
        pb4Var.setStarParticlesView(xbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = jwb.Bk;
        canvas.drawColor(vo2.f(0.5f, jwb.x0(null, i3, false), jwb.x0(null, jwb.h5, false)));
        pb4Var.setBackgroundBitmap(createBitmap);
        hw4 hw4Var = pb4Var.b;
        hw4Var.z = i3;
        hw4Var.A = jwb.Ak;
        hw4Var.b();
        frameLayout.addView(pb4Var, b1f.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131745622, null));
        ah4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, b1f.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        ewbVar2 = ((e) nn6Var).resourceProvider;
        s94 s94Var = new s94(1, ewbVar2, context);
        s94Var.a(2131231841, jh6.M0(2131745636, null), jh6.M0(2131745638, null));
        addView(r3[0], b1f.t(-1, -2, 55, 0, 0, 0, 6));
        ewbVar3 = ((e) nn6Var).resourceProvider;
        s94 s94Var2 = new s94(1, ewbVar3, context);
        s94Var2.a(2131231804, jh6.M0(2131745634, null), jh6.M0(2131745635, null));
        addView(r3[1], b1f.t(-1, -2, 55, 0, 0, 0, 6));
        ewbVar4 = ((e) nn6Var).resourceProvider;
        s94 s94Var3 = new s94(1, ewbVar4, context);
        s94[] s94VarArr = {s94Var, s94Var2, s94Var3};
        s94Var3.a(2131231810, am.H2(am.Q2(jh6.M0(2131745629, null), -1, 0, new rm6(this, (byte) 1), null), true, am.M(2.6666667f), am.M(1.0f)), jh6.M0(2131745633, null));
        addView(s94VarArr[2], b1f.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), b1f.p(0, 0, 1.0f, 119));
        l61 i4 = gwb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, b1f.t(-1, 48, 7, 0, 16, 0, 16));
    }

    @Override
    public final void g() {
        int i;
        if (this.s >= 0) {
            i = ((e) this.w).currentAccount;
            ConnectionsManager.getInstance(i).cancelRequest(this.s, true);
            this.s = -1;
        }
        this.f = false;
        this.b.setLoading(false);
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        String string;
        String string2;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        String str5;
        String str6;
        boolean z2;
        String H;
        String H2;
        this.d = bundle;
        if (bundle == null) {
            string = null;
        } else {
            string = bundle.getString("country");
        }
        String i0 = jh6.i0(2131750475, string);
        if (bundle == null) {
            str = i0;
            str2 = null;
            str4 = null;
            string2 = null;
            str3 = null;
            str6 = null;
            str5 = null;
            i = 0;
            j = 0;
        } else {
            String string3 = bundle.getString("product");
            string2 = bundle.getString("phoneFormated");
            String string4 = bundle.getString("phoneHash");
            String string5 = bundle.getString("support_email_email");
            String string6 = bundle.getString("support_email_subject");
            String string7 = bundle.getString("currency");
            long j2 = bundle.getLong("amount");
            i = bundle.getInt("premium_days");
            str = i0;
            str2 = string5;
            str3 = string3;
            str4 = string6;
            j = j2;
            str5 = string7;
            str6 = string4;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        s94[] s94VarArr = this.c;
        if (isEmpty) {
            s94VarArr[0].c.setText(jh6.M0(2131745638, null));
            z2 = false;
        } else {
            z2 = false;
            s94VarArr[0].c.setText(jh6.a0(null, null, 2131745637, str));
        }
        s94 s94Var = s94VarArr[2];
        if (i == 7) {
            H = jh6.M0(2131745633, null);
        } else {
            H = jh6.H(',', "SMSFee3TextDays", i);
        }
        s94Var.setSubtitle(H);
        this.a.setOnClickListener(new vg(this, str2, str4, string2, (byte) 12));
        l61 l61Var = this.b;
        l61Var.setEnabled(true);
        l61Var.setOnClickListener(null);
        if (o21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                l61Var.setVisibility(z3 ? 1 : 0);
                l61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = mj0.h().e(j, str5);
                l61Var.i(jh6.a0(null, null, 2131745623, objArr), z3, true);
                if (i == 7) {
                    H2 = jh6.M0(2131745627, null);
                } else {
                    H2 = jh6.H(',', "SMSFeePurchaseTextDays", i);
                }
                l61Var.g(H2, z3);
                l61Var.setOnClickListener(new ht0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            l61Var.setVisibility(z4 ? 1 : 0);
            l61Var.setLoading(z4);
            l61Var.setEnabled(z4);
            l61Var.i(jh6.M0(2131743487, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            l61Var.setVisibility(8);
            return;
        }
        l61Var.setVisibility(i2);
        l61Var.setLoading(true);
        ad7 ad7Var = new ad7(this, str3, str7, string2, i3, (byte) 21);
        if (!mj0.h().j()) {
            mj0.h().i.add(ad7Var);
        } else {
            ad7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm6.n(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void o() {
        int i;
        if (!this.f) {
            return;
        }
        TLRPC.TL_checkPaidAuth tL_checkPaidAuth = new TLRPC.TL_checkPaidAuth();
        tL_checkPaidAuth.form_id = this.r;
        tL_checkPaidAuth.phone_number = this.h;
        tL_checkPaidAuth.phone_code_hash = this.n;
        i = ((e) this.w).currentAccount;
        this.s = ConnectionsManager.getInstance(i).sendRequest(tL_checkPaidAuth, new z65(this, (byte) 9), 1096);
    }
}
