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
public final class y22 extends bn9 {
    public final fo0 j3;
    public final fo0 k3;
    public final Paint l3;
    public final Paint m3;
    public boolean n3;
    public boolean o3;
    public final d42 p3;

    public y22(d42 d42Var, Context context) {
        super(context, null);
        this.p3 = d42Var;
        i83 i83Var = i83.h;
        this.j3 = new fo0(320L, this, i83Var);
        this.k3 = new fo0(320L, this, i83Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, cm.M(8.0f), 0.0f, new int[]{0, -16777216}, (float[]) null, tileMode);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, cm.M(8.0f), 0.0f, new int[]{-16777216, 0}, (float[]) null, tileMode);
        Paint paint = new Paint(1);
        this.l3 = paint;
        Paint paint2 = new Paint(1);
        this.m3 = paint2;
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        this.o3 = false;
        this.n3 = false;
        super.dispatchDraw(canvas);
        this.j3.a(this.n3, true);
        this.k3.a(this.o3, true);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        boolean z2;
        float x = view.getX();
        float width = view.getWidth() + x;
        boolean z3 = true;
        if (x < cm.M(10.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (width > getMeasuredWidth() - cm.M(10.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            z3 = false;
        }
        this.n3 |= z;
        this.o3 |= z2;
        canvas.save();
        if (z3) {
            canvas.clipRect(cm.M(19.0f), 0, getMeasuredWidth() - cm.M(19.0f), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        if (z) {
            float M = cm.M(11.0f);
            canvas.saveLayer(M, getPaddingTop(), cm.M(19.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(le9.e(1.0f, this.j3.e, cm.M(8.0f), M), 0.0f);
            canvas.drawPaint(this.l3);
            canvas.restore();
            canvas.restore();
        }
        if (z2) {
            float measuredWidth = getMeasuredWidth() - cm.M(19.0f);
            canvas.saveLayer(measuredWidth, getPaddingTop(), getMeasuredWidth() - cm.M(11.0f), getMeasuredHeight() - getPaddingBottom(), null);
            super.drawChild(canvas, view, j);
            canvas.save();
            canvas.translate(nk4.z(1.0f, this.k3.e, cm.M(8.0f), measuredWidth), 0.0f);
            canvas.drawPaint(this.m3);
            canvas.restore();
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        w32 w32Var = this.p3.H2;
        if (w32Var != null) {
            int b = w32Var.b();
            int i3 = 0;
            for (int i4 = 0; i4 < b; i4++) {
                d42 d42Var = w32Var.T;
                int i5 = d42Var.Q2;
                SparseIntArray sparseIntArray = w32Var.O;
                int i6 = sparseIntArray.get(i4, -1);
                if (i6 < 0) {
                    t32 t32Var = w32Var.P;
                    if (t32Var == null) {
                        t32Var = new t32(d42Var, w32Var.c);
                        w32Var.P = t32Var;
                    }
                    fa5 fa5Var = t32Var.a;
                    String str = "";
                    TLRPC.User user = null;
                    if (w32Var.d(i4) == 1) {
                        int i7 = w32Var.e;
                        if (i4 >= i7 && i4 < w32Var.f) {
                            str = ((TLRPC.TL_attachMenuBot) w32Var.h.get(i4 - i7)).short_name;
                        } else {
                            int i8 = i4 - w32Var.N;
                            ArrayList arrayList = l47.d0(i5).n1;
                            if (i8 >= 0 && i8 < arrayList.size()) {
                                user = ep7.s1(i5).X1(Long.valueOf(((TLRPC.TL_topPeer) arrayList.get(i8)).peer.user_id));
                            }
                            if (user != null) {
                                str = gz2.m(0, user.first_name, user.last_name);
                            }
                        }
                    } else if (i4 == w32Var.d) {
                        str = on6.M0(2131752197, null);
                    } else if (i4 == w32Var.r) {
                        str = on6.M0(2131742711, null);
                    } else if (i4 == w32Var.n) {
                        str = on6.M0(2131752199, null);
                    } else if (i4 == w32Var.I) {
                        str = on6.M0(2131752179, null);
                    } else if (i4 == w32Var.s) {
                        str = on6.M0(2131753937, null);
                    } else if (i4 == w32Var.w) {
                        str = on6.M0(2131746791, null);
                    } else if (i4 == w32Var.y) {
                        str = on6.M0(2131753964, null);
                    } else if (i4 == w32Var.H) {
                        str = on6.M0(2131753927, null);
                    } else if (i4 == w32Var.x) {
                        str = on6.M0(2131743629, null);
                    } else if (i4 == w32Var.J) {
                        str = on6.M0(2131752168, null);
                    } else if (i4 == w32Var.L) {
                        str = on6.M0(2131752185, null);
                    } else if (i4 == w32Var.K) {
                        str = on6.M0(2131752198, null);
                    } else if (i4 == w32Var.M) {
                        str = on6.M0(2131753968, null);
                    }
                    fa5Var.setText(str);
                    i6 = (int) w32Var.P.a.d();
                    sparseIntArray.put(i4, i6);
                }
                i3 += i6;
            }
            w32Var.S = b;
            if (b > 0 && i3 < size) {
                int i9 = size - i3;
                int i10 = i9 / b;
                w32Var.Q = i10;
                w32Var.R = i9 - (i10 * b);
            } else {
                w32Var.Q = 0;
                w32Var.R = 0;
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof u32) {
                    ((u32) childAt).a.setAdditionalWidth(w32Var.E(RecyclerView.U(childAt)));
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
