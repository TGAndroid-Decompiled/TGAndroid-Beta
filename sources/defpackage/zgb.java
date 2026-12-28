package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
public final class zgb extends d01 implements uv7 {
    public va4 R1;
    public final px3 S1;
    public final px3 T1;
    public final FrameLayout U1;
    public final v61 V1;
    public boolean W1;
    public boolean X1;
    public aa5 Y1;
    public long Z1;
    public j2d a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final vgb e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public zgb(Context context, hr5 hr5Var, mjb mjbVar, aa5 aa5Var) {
        super(context, null, true, true, 2, hr5Var);
        this.e2 = new vgb(this, (byte) 0);
        this.Y1 = aa5Var;
        D();
        P0();
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-15.0f);
        px3 px3Var = new px3(context, ki6.M0(2131744082, null), true, false, -1, hr5Var);
        this.S1 = px3Var;
        px3Var.d(new vgb(this, (byte) 1));
        ox3 ox3Var = px3Var.d;
        ox3Var.setHandlesColor(-12476440);
        ox3Var.setCursorColor(-11230757);
        ox3Var.setText("https://");
        ox3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(2131747000, null));
        textView.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView.setGravity(17);
        int i = aje.i6;
        int u0 = aje.u0(i, this.K0);
        cke.X(textView, i, hr5Var);
        int M = nm.M(6.0f);
        int q1 = aje.q1(0.12f, u0);
        int q12 = aje.q1(0.15f, u0);
        wu9 h0 = aje.h0(M, M, M, M, q1, q12, q12);
        yje K = cke.K(0.12f, i);
        yje K2 = cke.K(0.15f, i);
        textView.setBackground(h0);
        cke.j(textView, h0, K, K2, hr5Var);
        cxh.b(textView, 0.1f, 1.5f);
        px3Var.addView(textView, nqh.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        oeb oebVar = new oeb(this, textView, (byte) 12);
        textView.setOnClickListener(new zx8(this, oebVar, (byte) 28));
        oebVar.run();
        ox3Var.addTextChangedListener(new q00(this, oebVar, (byte) 15));
        px3 px3Var2 = new px3(context, ki6.M0(2131744086, null), true, false, -1, hr5Var);
        this.T1 = px3Var2;
        px3Var2.d(new vgb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        v61 v61Var = new v61(hr5Var, context, true);
        this.V1 = v61Var;
        v61Var.i(ki6.M0(2131744095, null), false, true);
        v61Var.setOnClickListener(new ugb(this, (byte) 1));
        v61Var.setEnabled(W0(px3Var.getText().toString()));
        frameLayout.addView(v61Var, nqh.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        wgb wgbVar = new wgb(this);
        wgbVar.m = false;
        wgbVar.C = false;
        wgbVar.o(h63.h);
        wgbVar.n(350L);
        this.m1.setItemAnimator(wgbVar);
        kf9 kf9Var = this.m1;
        int i2 = this.v0;
        kf9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new us((uv7) this, context, (Object) mjbVar, (byte) 5));
        va4 va4Var = this.R1;
        if (va4Var != null) {
            va4Var.O(false);
        }
    }

    public static boolean X0(j2d j2dVar) {
        if (!(j2dVar instanceof p2d)) {
            if (!TextUtils.isEmpty(j2dVar.title) || !TextUtils.isEmpty(j2dVar.description)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        va4 va4Var = new va4(this.m1, getContext(), this.a, 0, true, new o7b(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = va4Var;
        return va4Var;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131744092, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean W0 = W0(str);
        vgb vgbVar = this.e2;
        nm.r(vgbVar);
        boolean z = this.b2;
        if (W0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                va4 va4Var = this.R1;
                if (va4Var != null) {
                    va4Var.O(true);
                }
            }
            nm.i3(vgbVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            va4 va4Var2 = this.R1;
            if (va4Var2 != null) {
                va4Var2.O(true);
            }
        }
        this.V1.setEnabled(W0);
    }

    public final void V0() {
        this.b2 = false;
        this.a2 = null;
        if (this.c2 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
            this.c2 = 0;
        }
        va4 va4Var = this.R1;
        if (va4Var != null) {
            va4Var.O(true);
        }
    }

    public final boolean W0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Pattern pattern = this.f2;
        if (pattern == null) {
            pattern = Pattern.compile("((https?)://|(www|ftp)\\.)?[a-z0-9-]+(\\.[a-z0-9-]+)+([/?]?.+)");
            this.f2 = pattern;
        }
        return pattern.matcher(str).find();
    }

    public final void Y0() {
        String str;
        if (!this.V1.h0) {
            return;
        }
        if (this.Y1 != null) {
            bd6 bd6Var = new bd6();
            bd6Var.c = this.S1.d.getText().toString();
            if (this.g2) {
                str = this.T1.d.getText().toString();
            } else {
                str = null;
            }
            bd6Var.b = str;
            bd6Var.d = this.a2;
            bd6Var.e = this.i2;
            bd6Var.f = this.h2;
            this.Y1.a(bd6Var);
            this.Y1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.y0 && this.Z1 != 0) {
            xo6 xo6Var = (xo6) objArr[0];
            for (int i3 = 0; i3 < xo6Var.m(); i3++) {
                j2d j2dVar = (j2d) xo6Var.n(i3);
                if (j2dVar != null && this.Z1 == j2dVar.id) {
                    if (X0(j2dVar)) {
                        j2dVar = null;
                    }
                    this.a2 = j2dVar;
                    this.b2 = false;
                    this.Z1 = 0L;
                    va4 va4Var = this.R1;
                    if (va4Var != null) {
                        va4Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        nm.x1(this.S1.d);
        nm.x1(this.T1.d);
        super.dismiss();
        yv7.f(this.a).n(this, yv7.y0);
    }

    @Override
    public final void show() {
        super.show();
        yv7.f(this.a).b(this, yv7.y0);
        nm.i3(new vgb(this, (byte) 2), 150L);
    }
}
