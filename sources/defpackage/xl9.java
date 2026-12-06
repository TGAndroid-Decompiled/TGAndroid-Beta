package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
public final class xl9 extends rz0 {
    public final int O1;
    public final mkc P1;
    public hhc Q1;
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final yq9 T1;
    public final FrameLayout U1;
    public final hw3 V1;
    public final g61 W1;
    public boolean X1;
    public int Y1;
    public TL_iv.RichMessage Z1;

    public xl9(int i, nvb nvbVar, mkc mkcVar, Context context) {
        super(context, null, true, false, nvbVar);
        this.O1 = i;
        this.P1 = mkcVar;
        int i2 = svb.a7;
        p0(i2);
        H(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131754045, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        int i3 = svb.G6;
        qwb.X(textView, i3, nvbVar);
        textView.setGravity(19);
        frameLayout.addView(textView, n0f.d(-1, 56.0f, 51, 22.0f, 6.0f, 56.0f, 0.0f));
        this.y1 = ul.M(-8.0f);
        ImageView k = xg4.k(context, 2131231275);
        k.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(k, i3, nvbVar, PorterDuff.Mode.SRC_IN);
        b7f.a(k);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final xl9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xl9 xl9Var = this.b;
                switch (b) {
                    case 0:
                        xl9Var.dismiss();
                        return;
                    default:
                        hw3 hw3Var = xl9Var.V1;
                        if (!xl9Var.X1) {
                            TL_iv.RichMessage richMessage = xl9Var.Z1;
                            if (richMessage != null) {
                                mkc mkcVar2 = xl9Var.P1;
                                if (mkcVar2 != null) {
                                    mkcVar2.a(richMessage);
                                }
                                xl9Var.dismiss();
                                return;
                            }
                            String trim = hw3Var.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                xl9Var.X1 = true;
                                xl9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                xl9Var.Y1 = ConnectionsManager.getInstance(xl9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new v55(xl9Var, (byte) 27));
                                ul.v1(hw3Var.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(k, n0f.d(48, 48.0f, 53, 0.0f, 10.0f, 12.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        yq9 yq9Var = new yq9(i, nvbVar, context);
        this.T1 = yq9Var;
        yq9Var.setPadding(ul.M(14.0f), ul.M(12.0f), ul.M(14.0f), ul.M(12.0f));
        int M = ul.M(12.0f);
        int i4 = svb.d6;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i4, nvbVar));
        mwb M2 = qwb.M(i4);
        yq9Var.setBackground(b0);
        qwb.j(yq9Var, b0, M2, null, nvbVar);
        frameLayout2.addView(yq9Var, n0f.c(-2.0f, -1));
        frameLayout2.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), 0);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.U1 = frameLayout3;
        hw3 hw3Var = new hw3(context, fg6.M0(2131754043, null), true, false, qh7.s1(i).n4.e0.f(), nvbVar);
        this.V1 = hw3Var;
        gw3 gw3Var = hw3Var.d;
        gw3Var.setImeOptions(6);
        gw3Var.setMaxLines(5);
        ShapeDrawable b02 = svb.b0(ul.M(20.0f), svb.w0(i4, nvbVar));
        mwb M3 = qwb.M(i4);
        hw3Var.setBackground(b02);
        qwb.j(hw3Var, b02, M3, null, nvbVar);
        gw3Var.addTextChangedListener(new wl9(this));
        frameLayout3.addView(hw3Var, n0f.c(-2.0f, -1));
        frameLayout3.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        g61 i5 = pvb.i(24, nvbVar, context, true);
        this.W1 = i5;
        i5.i(fg6.M0(2131754044, null), false, true);
        i5.setOnClickListener(new View.OnClickListener(this) {
            public final xl9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xl9 xl9Var = this.b;
                switch (b) {
                    case 0:
                        xl9Var.dismiss();
                        return;
                    default:
                        hw3 hw3Var2 = xl9Var.V1;
                        if (!xl9Var.X1) {
                            TL_iv.RichMessage richMessage = xl9Var.Z1;
                            if (richMessage != null) {
                                mkc mkcVar2 = xl9Var.P1;
                                if (mkcVar2 != null) {
                                    mkcVar2.a(richMessage);
                                }
                                xl9Var.dismiss();
                                return;
                            }
                            String trim = hw3Var2.d.getText().toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                xl9Var.X1 = true;
                                xl9Var.W1.setLoading(true);
                                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = new TLRPC.TL_messages_composeRichMessageWithAI();
                                TL_aicompose.inputAiComposeToneSingleUse inputaicomposetonesingleuse = new TL_aicompose.inputAiComposeToneSingleUse();
                                inputaicomposetonesingleuse.custom_prompt = trim;
                                tL_messages_composeRichMessageWithAI.tone = inputaicomposetonesingleuse;
                                xl9Var.Y1 = ConnectionsManager.getInstance(xl9Var.O1).sendRequest(tL_messages_composeRichMessageWithAI, new v55(xl9Var, (byte) 27));
                                ul.v1(hw3Var2.d);
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.b.addView(i5, n0f.d(-1, 48.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).leftMargin += this.s0;
        ((ViewGroup.MarginLayoutParams) i5.getLayoutParams()).rightMargin += this.s0;
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        ce9 ce9Var = this.j1;
        int i6 = this.s0;
        ce9Var.setPadding(i6, 0, i6, ul.M(72.0f));
        this.j1.setClipToPadding(false);
        this.Q1.O(false);
        T0();
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.O1, 0, true, new hp8(this, (byte) 13), this.H0);
        this.Q1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131754045, null);
    }

    public final void T0() {
        TL_iv.RichMessage richMessage = this.Z1;
        g61 g61Var = this.W1;
        if (richMessage != null) {
            g61Var.setEnabled(true);
        } else {
            g61Var.setEnabled(!TextUtils.isEmpty(this.V1.d.getText().toString().trim()));
        }
    }

    @Override
    public final void dismiss() {
        if (this.Y1 != 0) {
            ConnectionsManager.getInstance(this.O1).cancelRequest(this.Y1, true);
            this.Y1 = 0;
        }
        ul.v1(this.V1.d);
        super.dismiss();
    }

    @Override
    public final void show() {
        super.show();
        ul.f3(new u79(this, (byte) 13), 200L);
    }
}
