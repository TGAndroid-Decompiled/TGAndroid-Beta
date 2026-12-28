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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class zn6 extends fva {
    public final ImageView a;
    public final v61 b;
    public final xa4[] c;
    public Bundle d;
    public String e;
    public boolean f;
    public String h;
    public String n;
    public long r;
    public int s;
    public final po6 w;

    public zn6(po6 po6Var, Context context) {
        super(context);
        wie wieVar;
        wie wieVar2;
        wie wieVar3;
        wie wieVar4;
        this.w = po6Var;
        this.c = r3;
        this.s = -1;
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(0, 0, 0, nm.M(16.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, nqh.o(-1, 200));
        wb wbVar = new wb(context, (byte) 4);
        frameLayout.addView(wbVar, nqh.e(-1, 200, 119));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231253);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = aje.A6;
        wieVar = ((e) po6Var).resourceProvider;
        cke.s(imageView, i, wieVar, PorterDuff.Mode.SRC_IN);
        int i2 = aje.c6;
        wu9 d0 = aje.d0(aje.v0(null, i2, false), 1, -1);
        yje M = cke.M(i2);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, null);
        frameLayout.addView(imageView, nqh.d(32, 32.0f, 53, 0.0f, 16.0f, -2.0f, 0.0f));
        yc4 yc4Var = new yc4(context, 1, 1, (byte) 2);
        yc4Var.setStarParticlesView(wbVar);
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i3 = aje.vk;
        canvas.drawColor(ro2.f(0.5f, aje.v0(null, i3, false), aje.v0(null, aje.b5, false)));
        yc4Var.setBackgroundBitmap(createBitmap);
        ay4 ay4Var = yc4Var.b;
        ay4Var.z = i3;
        ay4Var.A = aje.uk;
        ay4Var.b();
        frameLayout.addView(yc4Var, nqh.e(160, 160, 1));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131745528, null));
        rh4.w(textView, i, null, 1, 20.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 49, 16.0f, 152.0f, 16.0f, 0.0f));
        wieVar2 = ((e) po6Var).resourceProvider;
        xa4 xa4Var = new xa4(1, wieVar2, context);
        xa4Var.a(2131231846, ki6.M0(2131745542, null), ki6.M0(2131745544, null));
        addView(r3[0], nqh.t(-1, -2, 55, 0, 0, 0, 6));
        wieVar3 = ((e) po6Var).resourceProvider;
        xa4 xa4Var2 = new xa4(1, wieVar3, context);
        xa4Var2.a(2131231809, ki6.M0(2131745540, null), ki6.M0(2131745541, null));
        addView(r3[1], nqh.t(-1, -2, 55, 0, 0, 0, 6));
        wieVar4 = ((e) po6Var).resourceProvider;
        xa4 xa4Var3 = new xa4(1, wieVar4, context);
        xa4[] xa4VarArr = {xa4Var, xa4Var2, xa4Var3};
        xa4Var3.a(2131231815, nm.J2(nm.S2(ki6.M0(2131745535, null), -1, 0, new vn6(this, (byte) 1), null), true, nm.M(2.6666667f), nm.M(1.0f)), ki6.M0(2131745539, null));
        addView(xa4VarArr[2], nqh.t(-1, -2, 55, 0, 0, 0, 6));
        addView(new Space(context), nqh.p(0, 0, 1.0f, 119));
        v61 h = emb.h(24, null, context, true);
        this.b = h;
        h.setLoading(true);
        addView(h, nqh.t(-1, 48, 7, 0, 16, 0, 16));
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
        String i0 = ki6.i0(2131750439, string);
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
        xa4[] xa4VarArr = this.c;
        if (isEmpty) {
            xa4VarArr[0].c.setText(ki6.M0(2131745544, null));
            z2 = false;
        } else {
            z2 = false;
            xa4VarArr[0].c.setText(ki6.a0(null, null, 2131745543, str));
        }
        xa4 xa4Var = xa4VarArr[2];
        if (i == 7) {
            H = ki6.M0(2131745539, null);
        } else {
            H = ki6.H(',', "SMSFee3TextDays", i);
        }
        xa4Var.setSubtitle(H);
        this.a.setOnClickListener(new th(this, str2, str4, string2, (byte) 12));
        v61 v61Var = this.b;
        v61Var.setEnabled(true);
        v61Var.setOnClickListener(null);
        if (y21.b()) {
            if (!TextUtils.isEmpty(str5) && j > 0) {
                boolean z3 = z2;
                v61Var.setVisibility(z3 ? 1 : 0);
                v61Var.setLoading(z3);
                Object[] objArr = new Object[1];
                objArr[z3 ? 1 : 0] = ck0.h().e(j, str5);
                v61Var.i(ki6.a0(null, null, 2131745529, objArr), z3, true);
                if (i == 7) {
                    H2 = ki6.M0(2131745533, null);
                } else {
                    H2 = ki6.H(',', "SMSFeePurchaseTextDays", i);
                }
                v61Var.g(H2, z3);
                v61Var.setOnClickListener(new xt0(this, str5, j, str6, string2, i));
                return;
            }
            boolean z4 = z2;
            v61Var.setVisibility(z4 ? 1 : 0);
            v61Var.setLoading(z4);
            v61Var.setEnabled(z4);
            v61Var.i(ki6.M0(2131743362, null), z4, true);
            return;
        }
        int i2 = z2;
        int i3 = i;
        String str7 = str6;
        if (TextUtils.isEmpty(str3)) {
            v61Var.setVisibility(8);
            return;
        }
        v61Var.setVisibility(i2);
        v61Var.setLoading(true);
        qd7 qd7Var = new qd7(this, str3, str7, string2, i3, (byte) 21);
        if (!ck0.h().j()) {
            ck0.h().i.add(qd7Var);
        } else {
            qd7Var.run();
        }
    }

    public final void n(java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn6.n(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void o() {
        int i;
        if (!this.f) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.form_id = this.r;
        tLMethod.phone_number = this.h;
        tLMethod.phone_code_hash = this.n;
        i = ((e) this.w).currentAccount;
        this.s = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new wj5(this, (byte) 6), 1096);
    }
}
