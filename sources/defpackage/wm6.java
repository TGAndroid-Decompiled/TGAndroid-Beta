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
public final class wm6 extends nva {
    public final ImageView a;
    public final l61 b;
    public final t94[] c;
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
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        iwb iwbVar4;
        this.w = nn6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, bm.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, k1f.o(-1, 200));
        yb ybVar = new yb(context, (byte) 4);
        frameLayout.addView(ybVar, k1f.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231250);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = nwb.G6;
        iwbVar = ((e) nn6Var).resourceProvider;
        lxb.s(imageView, i, iwbVar, PorterDuff.Mode.SRC_IN);
        int i2 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.x0(null, i2, false), 1, -1);
        hxb M = lxb.M(i2);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M, null);
        frameLayout.addView(imageView, k1f.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        qb4 qb4Var = new qb4(context, 1, 1, (byte) 2);
        qb4Var.setStarParticlesView(ybVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = nwb.Bk;
        canvas.drawColor(vo2.f(0.5f, nwb.x0(null, i3, false), nwb.x0(null, nwb.h5, false)));
        qb4Var.setBackgroundBitmap(createBitmap);
        jw4 jw4Var = qb4Var.b;
        jw4Var.z = i3;
        jw4Var.A = nwb.Ak;
        jw4Var.b();
        frameLayout.addView(qb4Var, k1f.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131745630, null));
        bh4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, k1f.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        iwbVar2 = ((e) nn6Var).resourceProvider;
        t94 t94Var = new t94(1, iwbVar2, context);
        t94Var.a(2131231841, kh6.M0(2131745644, null), kh6.M0(2131745646, null));
        addView(r3[0], k1f.t(-1, -2, 55, 0, 0, 0, 6));
        iwbVar3 = ((e) nn6Var).resourceProvider;
        t94 t94Var2 = new t94(1, iwbVar3, context);
        t94Var2.a(2131231804, kh6.M0(2131745642, null), kh6.M0(2131745643, null));
        addView(r3[1], k1f.t(-1, -2, 55, 0, 0, 0, 6));
        iwbVar4 = ((e) nn6Var).resourceProvider;
        t94 t94Var3 = new t94(1, iwbVar4, context);
        t94[] t94VarArr = {t94Var, t94Var2, t94Var3};
        t94Var3.a(2131231810, bm.H2(bm.Q2(kh6.M0(2131745637, null), -1, 0, new sm6(this, (byte) 1), null), true, bm.M(2.6666667f), bm.M(1.0f)), kh6.M0(2131745641, null));
        addView(t94VarArr[2], k1f.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), k1f.p(0, 0, 1.0f, 119));
        l61 i4 = kwb.i(24, null, context, true);
        this.b = i4;
        i4.setLoading(true);
        addView(i4, k1f.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = kh6.i0(2131750474, string);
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
        t94[] t94VarArr = this.c;
        if (isEmpty) {
            t94VarArr[0].c.setText(kh6.M0(2131745646, null));
            z2 = false;
        } else {
            z2 = false;
            t94VarArr[0].c.setText(kh6.a0(null, null, 2131745645, str));
        }
        t94 t94Var = t94VarArr[2];
        if (i == 7) {
            H = kh6.M0(2131745641, null);
        } else {
            H = kh6.H(',', "SMSFee3TextDays", i);
        }
        t94Var.setSubtitle(H);
        this.a.setOnClickListener(new wg(this, str2, str4, string2, (byte) 12));
        l61 l61Var = this.b;
        l61Var.setEnabled(true);
        l61Var.setOnClickListener(null);
        if (o21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                l61Var.setVisibility(z3 ? 1 : 0);
                l61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = lj0.h().e(j, str5);
                l61Var.i(kh6.a0(null, null, 2131745631, objArr), z3, true);
                if (i == 7) {
                    H2 = kh6.M0(2131745635, null);
                } else {
                    H2 = kh6.H(',', "SMSFeePurchaseTextDays", i);
                }
                l61Var.g(H2, z3);
                l61Var.setOnClickListener(new ht0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            l61Var.setVisibility(z4 ? 1 : 0);
            l61Var.setLoading(z4);
            l61Var.setEnabled(z4);
            l61Var.i(kh6.M0(2131743501, null), z4, true);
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
        md7 md7Var = new md7(this, str3, str7, string2, i3, (byte) 21);
        if (!lj0.h().j()) {
            lj0.h().i.add(md7Var);
        } else {
            md7Var.run();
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
