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
public abstract class web extends ScrollView implements xsb {
    public final lm E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public int L;
    public boolean M;
    public final atb a;
    public final l7 b;
    public final int c;
    public final w7a d;
    public final ArrayList e;
    public zf5 f;
    public final keb h;
    public boolean n;
    public vhc r;
    public final lm s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public web(Context context, atb atbVar, keb kebVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        q53 q53Var = q53.h;
        this.s = new lm(this, 0L, 300L, q53Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new lm(this, 0L, 300L, q53Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = atbVar;
        this.h = kebVar;
        setVerticalScrollBarEnabled(false);
        gl.v3(this, etb.w0(null, etb.d6, false));
        w7a w7aVar = new w7a(this, context);
        this.d = w7aVar;
        addView(w7aVar, vxe.c(-2.0f, -1));
        l7 l7Var = new l7((byte) 8, context, this);
        this.b = l7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            l7Var.setRevealOnFocusHint(false);
        }
        l7Var.setTextSize(1, 16.0f);
        cub.l(l7Var, 34, etb.Oi, atbVar);
        cub.X(l7Var, etb.G6, atbVar);
        int i2 = etb.Pi;
        cub.l(l7Var, 30, i2, atbVar);
        cub.l(l7Var, 36, i2, atbVar);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackgroundDrawable(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setTextIsSelectable(false);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setImeOptions(268435462);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        w7aVar.addView(l7Var);
        l7Var.setHintText(ue6.M0(2131745554, null));
        this.c = (int) l7Var.getPaint().measureText(ue6.M0(2131745554, null));
        l7Var.addTextChangedListener(new uk6(this, (byte) 15));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int scrollY;
        float scrollY2 = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY2, getWidth(), getHeight() + scrollY, 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY2);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY2, getWidth(), gl.M(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - gl.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - gl.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = nm9.v(20.0f, this.J, rect.top);
        rect.bottom = nm9.v(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        w7a w7aVar = this.d;
        if (w7aVar != null) {
            w7aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(vhc vhcVar) {
        this.r = vhcVar;
    }

    public void setText(CharSequence charSequence) {
        this.n = true;
        this.b.setText(charSequence);
        this.n = false;
    }

    @Override
    public final void updateColors() {
        atb atbVar = this.a;
        l7 l7Var = this.b;
        if (l7Var != null) {
            try {
                l7Var.setHintColor(etb.v0(etb.Oi, atbVar));
                int i = etb.Pi;
                l7Var.setCursorColor(etb.v0(i, atbVar));
                l7Var.setHandlesColor(etb.v0(i, atbVar));
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        gl.v3(this, etb.w0(null, etb.d6, false));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
