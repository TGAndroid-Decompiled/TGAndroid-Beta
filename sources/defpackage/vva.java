package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
public final class vva extends pza {
    public final float[] H0;
    Path I0;
    public final float[] J0;
    public final bwa K0;

    public vva(bwa bwaVar, Context context, vsb vsbVar, lna lnaVar, i10 i10Var, i10 i10Var2, i10 i10Var3, i10 i10Var4, i10 i10Var5, i10 i10Var6) {
        super(context, vsbVar, lnaVar, i10Var, null, i10Var2, i10Var3, i10Var4, i10Var5, i10Var6);
        this.K0 = bwaVar;
        this.H0 = new float[3];
        this.I0 = new Path();
        this.J0 = new float[8];
    }

    @Override
    public final void d(vya vyaVar) {
        super.d(vyaVar);
        this.K0.X0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.I0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final int getFinalHeight() {
        return gl.M(315.0f);
    }

    @Override
    public final float getRealHeight() {
        return gl.M(315.0f);
    }

    @Override
    public final void k(int i) {
        o81[] o81VarArr;
        bwa bwaVar = this.K0;
        ImageView imageView = bwaVar.e2;
        ImageView imageView2 = bwaVar.d2;
        if (imageView2 != null && zsb.F1(imageView2.getBackground(), i, false)) {
            imageView2.invalidate();
        }
        if (imageView != null && zsb.F1(imageView.getBackground(), i, false)) {
            imageView.invalidate();
        }
        for (o81 o81Var : bwaVar.Q1) {
            Drawable background = o81Var.getBackground();
            hn hnVar = (hn) o81Var.d;
            if (zsb.F1(background, i, false)) {
                o81Var.invalidate();
            }
            int f = yn2.f(0.33f, i, -1);
            float[] fArr = this.H0;
            Color.colorToHSV(f, fArr);
            fArr[1] = Math.min(1.0f, fArr[1] * 1.1f);
            fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
            int HSVToColor = Color.HSVToColor(fArr);
            if (hnVar.getSizeableBackground() instanceof gza) {
                ((gza) hnVar.getSizeableBackground()).b.setColor(HSVToColor);
                hnVar.invalidate();
            } else if (zsb.F1(hnVar.getSizeableBackground(), HSVToColor, false)) {
                hnVar.invalidate();
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = gl.M(12.0f);
        float[] fArr = this.J0;
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        this.I0.rewind();
        this.I0.addRoundRect(0.0f, 0.0f, i, i2, this.J0, Path.Direction.CW);
    }
}
