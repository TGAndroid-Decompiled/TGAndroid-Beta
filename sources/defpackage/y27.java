package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class y27 extends FrameLayout {
    public final rb0 a;
    public final de0 b;
    public final xpa c;
    public final xpa d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public y27(Context context, final x27 x27Var, boolean z) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        int i6;
        float f5;
        float f6;
        int i7;
        int M;
        this.a = new rb0((trb) null);
        de0 de0Var = new de0(getContext());
        this.b = de0Var;
        xpa xpaVar = new xpa(getContext());
        this.c = xpaVar;
        xpa xpaVar2 = new xpa(getContext());
        this.d = xpaVar2;
        de0Var.setRoundRadius(hl.M(23.0f));
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(de0Var, rwe.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xpaVar.setGravity(i2);
        xpaVar.setMaxLines(1);
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setTextSize(17);
        xpaVar.setTypeface(hl.o());
        boolean z2 = xd6.a0;
        if (z2) {
            f = 12.0f;
        } else {
            f = 74.0f;
        }
        if (z2) {
            f2 = 74.0f;
        } else {
            f2 = 12.0f;
        }
        addView(xpaVar, rwe.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xpaVar2.setGravity(i3);
        xpaVar2.setMaxLines(1);
        vsb.W(xpaVar2, xrb.y6, null);
        xpaVar2.setTextSize(14);
        boolean z3 = xd6.a0;
        if (z3) {
            f3 = 12.0f;
        } else {
            f3 = 74.0f;
        }
        if (z3) {
            f4 = 74.0f;
        } else {
            f4 = 12.0f;
        }
        addView(xpaVar2, rwe.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = hl.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(prb.f(xrb.Fi, 16.0f));
        if (xd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setMaxLines(1);
        textView.setPadding(M2, 0, M2, 0);
        if (z) {
            i5 = 2131754371;
        } else {
            i5 = 2131754366;
        }
        textView.setText(xd6.M0(i5, null));
        vsb.X(textView, xrb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(hl.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final y27 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                x27 x27Var2 = x27Var;
                y27 y27Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = y27Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((k37) x27Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = y27Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((k37) x27Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = xd6.a0;
        if (z4) {
            i6 = 5;
            f5 = 0.0f;
        } else {
            i6 = 3;
            f5 = 73.0f;
        }
        if (z4) {
            f6 = 73.0f;
        } else {
            f6 = 0.0f;
        }
        addView(textView, rwe.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = hl.M(16.0f);
        textView2.setBackground(xrb.i0(M3, M3, M3, M3, 0, xrb.w0(null, xrb.i6, false), -16777216));
        if (xd6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(xd6.M0(2131751326, null));
        vsb.X(textView2, xrb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(hl.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final y27 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                x27 x27Var2 = x27Var;
                y27 y27Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = y27Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((k37) x27Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = y27Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((k37) x27Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, hl.M(32.0f), xd6.a0 ? 5 : 3);
        layoutParams.topMargin = hl.M(62.0f);
        if (xd6.a0) {
            M = 0;
        } else {
            M = (int) (hl.M(79.0f) + measureText);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = xd6.a0 ? (int) (measureText + hl.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public de0 getAvatarImageView() {
        return this.b;
    }

    public TLRPC.TL_chatInviteImporter getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f) {
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(107.0f), 1073741824));
    }
}
