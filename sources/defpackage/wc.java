package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class wc extends LinearLayout implements ss7 {
    public static final int h = 0;
    public final int a;
    public final e b;
    public final wue c;
    public final vc d;
    public int e;
    public boolean f;

    public wc(Context context, int i, e eVar, wue wueVar) {
        super(context);
        this.e = Integer.MAX_VALUE;
        this.a = i;
        this.b = eVar;
        this.c = wueVar;
        setOrientation(0);
        setGravity(16);
        vc vcVar = new vc(this, context);
        this.d = vcVar;
        vcVar.setOnClickListener(new j1(this, (byte) 7));
        u8i.b(vcVar, 0.05f, 1.2f);
        addView(vcVar, g2i.r(-2, 26, 16));
        a();
    }

    public final void a() {
        String str;
        String M0;
        oc c = oc.c(this.a);
        agd agdVar = (agd) c.h;
        int i = ave.Fe;
        wue wueVar = this.c;
        int u0 = ave.u0(i, wueVar);
        if (agdVar == null) {
            str = null;
        } else if (!TextUtils.isEmpty(agdVar.model_name)) {
            str = agdVar.model_name;
        } else {
            str = agdVar.model;
        }
        vc vcVar = this.d;
        TextView textView = vcVar.a;
        TextView textView2 = vcVar.b;
        if (TextUtils.isEmpty(str)) {
            str = rf6.M0(2131754273, null);
        }
        textView.setText(str);
        vcVar.a.setTextColor(u0);
        String b = c.b();
        b.getClass();
        int i2 = 0;
        char c2 = 65535;
        switch (b.hashCode()) {
            case -1289163222:
                if (b.equals("expert")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3135580:
                if (b.equals("fast")) {
                    c2 = 1;
                    break;
                }
                break;
            case 111384492:
                if (b.equals("ultra")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                M0 = rf6.M0(2131754279, null);
                break;
            case 1:
                M0 = rf6.M0(2131754278, null);
                break;
            case 2:
                M0 = rf6.M0(2131754275, null);
                break;
            default:
                M0 = rf6.M0(2131754277, null);
                break;
        }
        textView2.setText(M0);
        textView2.setTextColor(ave.q1(0.5f, u0));
        textView2.setVisibility((agdVar == null || !agdVar.effort_supported) ? 8 : 8);
        if (!this.f || vcVar.getBackground() != null) {
            this.f = true;
            int M = pm.M(13.0f);
            int q1 = ave.q1(0.06f, ave.u0(i, wueVar));
            int q12 = ave.q1(0.12f, u0);
            vcVar.setBackground(ave.h0(M, M, M, M, q1, q12, q12));
        }
        vcVar.requestLayout();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dd ddVar;
        if (i == ws7.g4) {
            a();
            e eVar = this.b;
            if ((eVar instanceof wu1) && (ddVar = ((wu1) eVar).xc) != null) {
                zc zcVar = ddVar.H;
                if (ddVar.c.g(ddVar)) {
                    zcVar.c();
                    zcVar.d(true);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).a(this, ws7.g4);
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.g4);
    }

    public void setChipMaxWidth(int i) {
        if (this.e != i) {
            this.e = i;
            this.d.requestLayout();
        }
    }
}
