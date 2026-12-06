package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w12 extends ce9 {
    public final in0 g3;
    public final in0 h3;
    public final Paint i3;
    public final Paint j3;
    public boolean k3;
    public boolean l3;
    public final b32 m3;

    public w12(b32 b32Var, Context context) {
        super(context, null);
        this.m3 = b32Var;
        n63 n63Var = n63.h;
        this.g3 = new in0(320L, this, n63Var);
        this.h3 = new in0(320L, this, n63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, ul.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, ul.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
        Paint paint = new Paint(1);
        this.i3 = paint;
        Paint paint2 = new Paint(1);
        this.j3 = paint2;
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.l3 = false;
        this.k3 = false;
        super.dispatchDraw(canvas);
        this.g3.a(this.k3, true);
        this.h3.a(this.l3, true);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        boolean z2;
        float x = view.getX();
        float width = view.getWidth() + x;
        boolean z3 = true;
        if (x < ul.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - ul.M(10.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            z3 = false;
        }
        this.k3 |= z;
        this.l3 |= z2;
        canvas.save();
        if (z3) {
            canvas.clipRect(ul.M(19.0f), 0, getMeasuredWidth() - ul.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = ul.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), ul.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(ez6.B(1.0f, this.g3.e, ul.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.i3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - ul.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - ul.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(xg4.A(1.0f, this.h3.e, ul.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.j3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        u22 u22Var = this.m3.E2;
        if (u22Var != null) {
            int b = u22Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                b32 b32Var = u22Var.Q;
                int i5 = b32Var.N2;
                SparseIntArray sparseIntArray = u22Var.L;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    r22 r22Var = u22Var.M;
                    if (r22Var == null) {
                        r22Var = new r22(b32Var, u22Var.c);
                        u22Var.M = r22Var;
                    }
                    t35 t35Var = r22Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (u22Var.d(i4) == 1) {
                        int i7 = u22Var.e;
                        if (i4 >= i7 && i4 < u22Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) u22Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - u22Var.K;
                            ArrayList arrayList = yw6.d0(i5).k1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = qh7.s1(i5).X1(Long.valueOf(((TLRPC.TL_topPeer) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = nx2.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == u22Var.d) {
                        str = fg6.M0(2131752196, null);
                    } else if (i4 == u22Var.r) {
                        str = fg6.M0(2131742787, null);
                    } else if (i4 == u22Var.n) {
                        str = fg6.M0(2131752198, null);
                    } else if (i4 == u22Var.F) {
                        str = fg6.M0(2131752178, null);
                    } else if (i4 == u22Var.s) {
                        str = fg6.M0(2131753937, null);
                    } else if (i4 == u22Var.w) {
                        str = fg6.M0(2131746860, null);
                    } else if (i4 == u22Var.y) {
                        str = fg6.M0(2131753964, null);
                    } else if (i4 == u22Var.E) {
                        str = fg6.M0(2131753927, null);
                    } else if (i4 == u22Var.x) {
                        str = fg6.M0(2131743704, null);
                    } else if (i4 == u22Var.G) {
                        str = fg6.M0(2131752167, null);
                    } else if (i4 == u22Var.I) {
                        str = fg6.M0(2131752184, null);
                    } else if (i4 == u22Var.H) {
                        str = fg6.M0(2131752197, null);
                    } else if (i4 == u22Var.J) {
                        str = fg6.M0(2131753968, null);
                    }
                    t35Var.setText(str);
                    i6 = (int) u22Var.M.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            u22Var.P = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                u22Var.N = i10;
                u22Var.O = i9 - (i10 * b);
            } else {
                u22Var.N = 0;
                u22Var.O = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof s22) {
                    ((s22) childAt).a.setAdditionalWidth(u22Var.E(RecyclerView.S(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
