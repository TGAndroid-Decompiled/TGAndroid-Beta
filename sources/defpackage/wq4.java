package defpackage;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class wq4 extends FrameLayout implements bwb {
    public final boolean a;
    public final CharSequence b;
    public final vq4 c;
    public final zm d;
    public final zm e;
    public final xq4 f;

    public wq4(xq4 xq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = xq4Var;
        this.a = z;
        String M0 = jh6.M0(2131750605, null);
        String M02 = jh6.M0(2131750604, null);
        if (charSequence == null) {
            spannableStringBuilder = "";
        } else {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        }
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.a = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        view.b = textPaint2;
        Paint paint = new Paint(1);
        view.c = paint;
        view.d = new Path();
        float[] fArr = new float[8];
        view.e = fArr;
        Paint paint2 = new Paint(1);
        view.w = paint2;
        Paint paint3 = new Paint(1);
        view.x = paint3;
        view.y = new Matrix();
        view.E = new Matrix();
        int i3 = jwb.ti;
        textPaint.setColor(jwb.r1(0.8f, jwb.x0(null, i3, false)));
        gp9.p(textPaint, am.M(15.33f));
        int i4 = jwb.o6;
        textPaint2.setColor(jwb.x0(null, i4, false));
        gp9.p(textPaint2, am.M(17.0f));
        paint.setColor(jwb.x0(null, jwb.Ii, false));
        ho hoVar = new ho(false, true, true);
        view.F = hoVar;
        hoVar.n(0.3f, 250L, r63.h);
        hoVar.setCallback(view);
        hoVar.w(am.M(11.66f));
        hoVar.u(jwb.x0(null, jwb.d6, false));
        hoVar.x(am.o());
        hoVar.b = 1;
        int r1 = jwb.r1(0.8f, jwb.x0(null, i3, false));
        int x0 = jwb.x0(null, i4, false);
        ysb ysbVar = new ysb(vq4.a(M0), 15.33f, am.o());
        ysbVar.q(view);
        ysbVar.a.setColor(r1);
        view.f = ysbVar;
        CharSequence a = vq4.a(spannableStringBuilder);
        ysb ysbVar2 = new ysb(a, 15.33f, am.o());
        ysbVar2.q(view);
        TextPaint textPaint3 = ysbVar2.a;
        textPaint3.setColor(x0);
        view.h = ysbVar2;
        ysbVar2.p(ca7.D5(ay3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        ysbVar2.n(i);
        ysb ysbVar3 = new ysb(vq4.a(M02), 15.33f, am.o());
        ysbVar3.q(view);
        ysbVar3.a.setColor(r1);
        view.n = ysbVar3;
        float M = am.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = am.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, am.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, am.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, b1f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        zm zmVar = new zm(context);
        this.d = zmVar;
        int i5 = jwb.G6;
        hxb.X(zmVar, i5, null);
        zmVar.setTextSize(1, 20.0f);
        zmVar.setTypeface(am.o());
        zmVar.setGravity(17);
        zmVar.setLineSpacing(am.M(-1.0f), 1.0f);
        CharSequence n = ay3.n(new SpannableStringBuilder(charSequence), zmVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = ca7.E5(n, arrayList, zmVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        zmVar.setText(xq4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        zmVar.setCacheType(i2);
        zmVar.setEmojiColor(jwb.w0(jwb.Di, xq4Var.H0));
        addView(zmVar, b1f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        zm zmVar2 = new zm(context);
        this.e = zmVar2;
        hxb.X(zmVar2, i5, null);
        zmVar2.setTextSize(1, 14.0f);
        zmVar2.setLines(2);
        zmVar2.setGravity(17);
        zmVar2.setLineSpacing(0.0f, 1.15f);
        addView(zmVar2, b1f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        xq4 xq4Var = this.f;
        ArrayList arrayList = xq4Var.X1;
        boolean z = xq4Var.S1;
        CharSequence charSequence = this.b;
        zm zmVar = this.e;
        if (z) {
            zmVar.setText(am.U2(jh6.V(null, null, 2131750591, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            vq4 vq4Var = this.c;
            ho hoVar = vq4Var.F;
            if (i > 0) {
                str = gp9.k(i, "+");
            } else {
                str = "";
            }
            hoVar.t(str, false, true);
            vq4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                zmVar.setText(am.U2(jh6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            zmVar.setText(am.U2(jh6.V(null, null, 2131750595, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            zmVar.setText(am.U2(jh6.V(null, null, 2131750596, charSequence)));
        } else {
            zmVar.setText(am.U2(jh6.V(null, null, 2131750595, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            zm zmVar = this.d;
            if (zmVar != null) {
                int i = jwb.Di;
                xq4 xq4Var = this.f;
                int i2 = xq4.w2;
                zmVar.setEmojiColor(jwb.w0(i, xq4Var.H0));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
