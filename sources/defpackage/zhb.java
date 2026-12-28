package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashSet;
public abstract class zhb extends ScrollView implements tie {
    public final sn H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public int O;
    public boolean P;
    public final wie a;
    public final l7 b;
    public final int c;
    public final dba d;
    public final ArrayList e;
    public pj5 f;
    public final ohb h;
    public boolean n;
    public d8f r;
    public final sn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public zhb(Context context, wie wieVar, ohb ohbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        h63 h63Var = h63.h;
        this.s = new sn(this, 0L, 300L, h63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new sn(this, 0L, 300L, h63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = wieVar;
        this.h = ohbVar;
        setVerticalScrollBarEnabled(false);
        nm.z3(this, aje.v0(null, aje.X5, false));
        dba dbaVar = new dba(this, context);
        this.d = dbaVar;
        addView(dbaVar, nqh.c(-2.0f, -1));
        l7 l7Var = new l7((byte) 8, context, this);
        this.b = l7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            l7Var.setRevealOnFocusHint(false);
        }
        l7Var.setTextSize(1, 16.0f);
        cke.l(l7Var, 34, aje.Gi, wieVar);
        cke.X(l7Var, aje.A6, wieVar);
        int i2 = aje.Hi;
        cke.l(l7Var, 30, i2, wieVar);
        cke.l(l7Var, 36, i2, wieVar);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackgroundDrawable(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setTextIsSelectable(false);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setImeOptions(268435462);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        dbaVar.addView(l7Var);
        l7Var.setHintText(ki6.M0(2131745398, null));
        this.c = (int) l7Var.getPaint().measureText(ki6.M0(2131745398, null));
        l7Var.addTextChangedListener(new h25(this, (byte) 24));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int scrollY;
        float scrollY2 = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY2, getWidth(), getHeight() + scrollY, 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY2);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY2, getWidth(), nm.M(8.0f) + scrollY, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - nm.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - nm.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = g59.v(20.0f, this.M, rect.top);
        rect.bottom = g59.v(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        dba dbaVar = this.d;
        if (dbaVar != null) {
            dbaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(d8f d8fVar) {
        this.r = d8fVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override
    public final void updateColors() {
        wie wieVar = this.a;
        l7 l7Var = this.b;
        if (l7Var != null) {
            try {
                l7Var.setHintColor(aje.u0(aje.Gi, wieVar));
                int i = aje.Hi;
                l7Var.setCursorColor(aje.u0(i, wieVar));
                l7Var.setHandlesColor(aje.u0(i, wieVar));
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        nm.z3(this, aje.v0(null, aje.X5, false));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
