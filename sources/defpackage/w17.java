package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class w17 extends FrameLayout {
    public final rb0 a;
    public final de0 b;
    public final qoa c;
    public final qoa d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public w17(Context context, final v17 v17Var, boolean z) {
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
        this.a = new rb0((kqb) null);
        de0 de0Var = new de0(getContext());
        this.b = de0Var;
        qoa qoaVar = new qoa(getContext());
        this.c = qoaVar;
        qoa qoaVar2 = new qoa(getContext());
        this.d = qoaVar2;
        de0Var.setRoundRadius(gl.M(23.0f));
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(de0Var, que.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        qoaVar.setGravity(i2);
        qoaVar.setMaxLines(1);
        nrb.W(qoaVar, pqb.G6, null);
        qoaVar.setTextSize(17);
        qoaVar.setTypeface(gl.o());
        boolean z2 = sc6.a0;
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
        addView(qoaVar, que.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        qoaVar2.setGravity(i3);
        qoaVar2.setMaxLines(1);
        nrb.W(qoaVar2, pqb.y6, null);
        qoaVar2.setTextSize(14);
        boolean z3 = sc6.a0;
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
        addView(qoaVar2, que.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = gl.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(gqb.f(pqb.Fi, 16.0f));
        if (sc6.a0) {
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
        textView.setText(sc6.M0(i5, null));
        nrb.X(textView, pqb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(gl.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final w17 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                v17 v17Var2 = v17Var;
                w17 w17Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = w17Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((i27) v17Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = w17Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((i27) v17Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = sc6.a0;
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
        addView(textView, que.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = gl.M(16.0f);
        textView2.setBackground(pqb.i0(M3, M3, M3, M3, 0, pqb.w0(null, pqb.i6, false), -16777216));
        if (sc6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(sc6.M0(2131751326, null));
        nrb.X(textView2, pqb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(gl.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final w17 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                v17 v17Var2 = v17Var;
                w17 w17Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = w17Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((i27) v17Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = w17Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((i27) v17Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, gl.M(32.0f), sc6.a0 ? 5 : 3);
        layoutParams.topMargin = gl.M(62.0f);
        if (sc6.a0) {
            M = 0;
        } else {
            M = (int) (gl.M(79.0f) + measureText);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = sc6.a0 ? (int) (measureText + gl.M(79.0f)) : 0;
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
            if (sc6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(107.0f), 1073741824));
    }
}
