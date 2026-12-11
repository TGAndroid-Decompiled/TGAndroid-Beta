package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class zgb extends wz0 implements nu7 {
    public q94 O1;
    public final jw3 P1;
    public final jw3 Q1;
    public final FrameLayout R1;
    public final l61 S1;
    public boolean T1;
    public boolean U1;
    public t75 V1;
    public long W1;
    public TLRPC.WebPage X1;
    public boolean Y1;
    public int Z1;
    public String a2;
    public final vgb b2;
    public Pattern c2;
    public boolean d2;
    public boolean e2;
    public boolean f2;

    public zgb(Context context, gq5 gq5Var, qjb qjbVar, t75 t75Var) {
        super(context, null, true, true, 2, gq5Var);
        this.b2 = new vgb(this, (byte) 0);
        this.V1 = t75Var;
        F();
        O0();
        this.y1 = am.M(4.0f);
        this.z1 = am.M(-15.0f);
        jw3 jw3Var = new jw3(context, jh6.M0(2131744205, null), true, false, -1, gq5Var);
        this.P1 = jw3Var;
        jw3Var.d(new vgb(this, (byte) 1));
        iw3 iw3Var = jw3Var.d;
        iw3Var.setHandlesColor(-12476440);
        iw3Var.setCursorColor(-11230757);
        iw3Var.setText("https://");
        iw3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(am.o());
        textView.setText(jh6.M0(2131747093, null));
        textView.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        textView.setGravity(17);
        int i = jwb.o6;
        int w0 = jwb.w0(i, this.H0);
        hxb.X(textView, i, gq5Var);
        int M = am.M(6.0f);
        int r1 = jwb.r1(0.12f, w0);
        int r12 = jwb.r1(0.15f, w0);
        pg0 i0 = jwb.i0(M, M, M, M, r1, r12, r12);
        dxb K = hxb.K(0.12f, i);
        dxb K2 = hxb.K(0.15f, i);
        textView.setBackground(i0);
        hxb.j(textView, i0, K, K2, gq5Var);
        n7f.b(textView, 0.1f, 1.5f);
        jw3Var.addView(textView, b1f.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        sdb sdbVar = new sdb(this, textView, (byte) 21);
        textView.setOnClickListener(new gx8(this, sdbVar, (byte) 29));
        sdbVar.run();
        iw3Var.addTextChangedListener(new a00(this, sdbVar, (byte) 14));
        jw3 jw3Var2 = new jw3(context, jh6.M0(2131744209, null), true, false, -1, gq5Var);
        this.Q1 = jw3Var2;
        jw3Var2.d(new vgb(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        l61 l61Var = new l61(gq5Var, context, true);
        this.S1 = l61Var;
        l61Var.i(jh6.M0(2131744218, null), false, true);
        l61Var.setOnClickListener(new ugb(this, (byte) 1));
        l61Var.setEnabled(V0(jw3Var.getText().toString()));
        frameLayout.addView(l61Var, b1f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        this.q1 = 0.2f;
        this.E1 = true;
        this.O0 = true;
        this.P0 = true;
        wgb wgbVar = new wgb(this);
        wgbVar.m = false;
        wgbVar.C = false;
        wgbVar.o(r63.h);
        wgbVar.n(350L);
        this.j1.setItemAnimator(wgbVar);
        ye9 ye9Var = this.j1;
        int i2 = this.s0;
        ye9Var.setPadding(i2, 0, i2, 0);
        this.j1.setOnItemClickListener(new hs((nu7) this, context, (Object) qjbVar, (byte) 5));
        q94 q94Var = this.O1;
        if (q94Var != null) {
            q94Var.O(false);
        }
    }

    public static boolean W0(TLRPC.WebPage webPage) {
        if (!(webPage instanceof TLRPC.TL_webPagePending)) {
            if (!TextUtils.isEmpty(webPage.title) || !TextUtils.isEmpty(webPage.description)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        q94 q94Var = new q94(this.j1, getContext(), this.a, 0, true, new p7b(this, (byte) 2), this.H0, (byte) 1);
        this.O1 = q94Var;
        return q94Var;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131744215, null);
    }

    public final void T0(String str) {
        if (str == null || TextUtils.equals(str, this.a2)) {
            return;
        }
        this.a2 = str;
        boolean V0 = V0(str);
        vgb vgbVar = this.b2;
        am.r(vgbVar);
        boolean z = this.Y1;
        if (V0) {
            if (!z || this.X1 != null) {
                this.Y1 = true;
                this.X1 = null;
                q94 q94Var = this.O1;
                if (q94Var != null) {
                    q94Var.O(true);
                }
            }
            am.g3(vgbVar, 700L);
        } else if (z || this.X1 != null) {
            this.Y1 = false;
            this.X1 = null;
            if (this.Z1 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
                this.Z1 = 0;
            }
            q94 q94Var2 = this.O1;
            if (q94Var2 != null) {
                q94Var2.O(true);
            }
        }
        this.S1.setEnabled(V0);
    }

    public final void U0() {
        this.Y1 = false;
        this.X1 = null;
        if (this.Z1 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.Z1, true);
            this.Z1 = 0;
        }
        q94 q94Var = this.O1;
        if (q94Var != null) {
            q94Var.O(true);
        }
    }

    public final boolean V0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Pattern pattern = this.c2;
        if (pattern == null) {
            pattern = Pattern.compile("((https?)://|(www|ftp)\\.)?[a-z0-9-]+(\\.[a-z0-9-]+)+([/?]?.+)");
            this.c2 = pattern;
        }
        return pattern.matcher(str).find();
    }

    public final void X0() {
        String str;
        if (!this.S1.e0) {
            return;
        }
        if (this.V1 != null) {
            yb6 yb6Var = new yb6();
            yb6Var.c = this.P1.d.getText().toString();
            if (this.d2) {
                str = this.Q1.d.getText().toString();
            } else {
                str = null;
            }
            yb6Var.b = str;
            yb6Var.d = this.X1;
            yb6Var.e = this.f2;
            yb6Var.f = this.e2;
            this.V1.a(yb6Var);
            this.V1 = null;
        }
        dismiss();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.y0 && this.W1 != 0) {
            vn6 vn6Var = (vn6) objArr[0];
            for (int i3 = 0; i3 < vn6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) vn6Var.n(i3);
                if (webPage != null && this.W1 == webPage.id) {
                    if (W0(webPage)) {
                        webPage = null;
                    }
                    this.X1 = webPage;
                    this.Y1 = false;
                    this.W1 = 0L;
                    q94 q94Var = this.O1;
                    if (q94Var != null) {
                        q94Var.O(true);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        am.w1(this.P1.d);
        am.w1(this.Q1.d);
        super.dismiss();
        ru7.f(this.a).n(this, ru7.y0);
    }

    @Override
    public final void show() {
        super.show();
        ru7.f(this.a).b(this, ru7.y0);
        am.g3(new vgb(this, (byte) 2), 150L);
    }
}
