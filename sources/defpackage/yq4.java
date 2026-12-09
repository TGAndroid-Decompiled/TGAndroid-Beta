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
public final class yq4 extends FrameLayout implements fwb {
    public final boolean a;
    public final CharSequence b;
    public final xq4 c;
    public final an d;
    public final an e;
    public final zq4 f;

    public yq4(zq4 zq4Var, Context context, boolean z, CharSequence charSequence, ArrayList arrayList, boolean z2) {
        super(context);
        CharSequence spannableStringBuilder;
        int i;
        int i2;
        this.f = zq4Var;
        this.a = z;
        String M0 = kh6.M0(2131750604, null);
        String M02 = kh6.M0(2131750603, null);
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
        int i3 = nwb.ti;
        textPaint.setColor(nwb.r1(0.8f, nwb.x0(null, i3, false)));
        op9.p(textPaint, bm.M(15.33f));
        int i4 = nwb.o6;
        textPaint2.setColor(nwb.x0(null, i4, false));
        op9.p(textPaint2, bm.M(17.0f));
        paint.setColor(nwb.x0(null, nwb.Ii, false));
        ho hoVar = new ho(false, true, true);
        view.F = hoVar;
        hoVar.n(0.3f, 250L, t63.h);
        hoVar.setCallback(view);
        hoVar.w(bm.M(11.66f));
        hoVar.u(nwb.x0(null, nwb.d6, false));
        hoVar.x(bm.o());
        hoVar.b = 1;
        int r1 = nwb.r1(0.8f, nwb.x0(null, i3, false));
        int x0 = nwb.x0(null, i4, false);
        dtb dtbVar = new dtb(xq4.a(M0), 15.33f, bm.o());
        dtbVar.q(view);
        dtbVar.a.setColor(r1);
        view.f = dtbVar;
        CharSequence a = xq4.a(spannableStringBuilder);
        dtb dtbVar2 = new dtb(a, 15.33f, bm.o());
        dtbVar2.q(view);
        TextPaint textPaint3 = dtbVar2.a;
        textPaint3.setColor(x0);
        view.h = dtbVar2;
        dtbVar2.p(pa7.C5(dy3.m(a, textPaint3.getFontMetricsInt(), false, null, 0), arrayList, textPaint3.getFontMetricsInt(), false));
        if (z2) {
            i = 26;
        } else {
            i = 0;
        }
        dtbVar2.n(i);
        dtb dtbVar3 = new dtb(xq4.a(M02), 15.33f, bm.o());
        dtbVar3.q(view);
        dtbVar3.a.setColor(r1);
        view.n = dtbVar3;
        float M = bm.M(3.0f);
        fArr[3] = M;
        fArr[2] = M;
        fArr[1] = M;
        fArr[0] = M;
        float M2 = bm.M(1.0f);
        fArr[7] = M2;
        fArr[6] = M2;
        fArr[5] = M2;
        fArr[4] = M2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, tileMode);
        view.r = linearGradient;
        paint2.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint2.setXfermode(new PorterDuffXfermode(mode));
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bm.M(80.0f), 0.0f, new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, tileMode);
        view.s = linearGradient2;
        paint3.setShader(linearGradient2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        this.c = view;
        addView((View) view, k1f.d(-1, 44.0f, 55, 0.0f, 17.33f, 0.0f, 0.0f));
        an anVar = new an(context);
        this.d = anVar;
        int i5 = nwb.G6;
        lxb.X(anVar, i5, null);
        anVar.setTextSize(1, 20.0f);
        anVar.setTypeface(bm.o());
        anVar.setGravity(17);
        anVar.setLineSpacing(bm.M(-1.0f), 1.0f);
        CharSequence n = dy3.n(new SpannableStringBuilder(charSequence), anVar.getPaint().getFontMetricsInt(), false, null, 0, 0.8f, 0);
        this.b = n;
        this.b = pa7.D5(n, arrayList, anVar.getPaint().getFontMetricsInt(), false, 0.8f, 0);
        anVar.setText(zq4Var.E0());
        if (z2) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        anVar.setCacheType(i2);
        anVar.setEmojiColor(nwb.w0(nwb.Di, zq4Var.H0));
        addView(anVar, k1f.d(-1, -2.0f, 48, 32.0f, 78.3f, 32.0f, 0.0f));
        an anVar2 = new an(context);
        this.e = anVar2;
        lxb.X(anVar2, i5, null);
        anVar2.setTextSize(1, 14.0f);
        anVar2.setLines(2);
        anVar2.setGravity(17);
        anVar2.setLineSpacing(0.0f, 1.15f);
        addView(anVar2, k1f.d(-1, -2.0f, 48, 32.0f, 113.0f, 32.0f, 0.0f));
        a();
    }

    public final void a() {
        int i;
        String str;
        int i2;
        zq4 zq4Var = this.f;
        ArrayList arrayList = zq4Var.X1;
        boolean z = zq4Var.S1;
        CharSequence charSequence = this.b;
        an anVar = this.e;
        if (z) {
            anVar.setText(bm.U2(kh6.V(null, null, 2131750590, charSequence)));
        } else if (this.a) {
            if (arrayList != null) {
                i = arrayList.size();
            } else {
                i = 0;
            }
            xq4 xq4Var = this.c;
            ho hoVar = xq4Var.F;
            if (i > 0) {
                str = op9.k(i, "+");
            } else {
                str = "";
            }
            hoVar.t(str, false, true);
            xq4Var.invalidate();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList != null) {
                    i2 = arrayList.size();
                } else {
                    i2 = 0;
                }
                anVar.setText(bm.U2(kh6.F("FolderLinkSubtitleChats", i2, charSequence)));
                return;
            }
            anVar.setText(bm.U2(kh6.V(null, null, 2131750594, charSequence)));
        } else if (arrayList != null && !arrayList.isEmpty()) {
            anVar.setText(bm.U2(kh6.V(null, null, 2131750595, charSequence)));
        } else {
            anVar.setText(bm.U2(kh6.V(null, null, 2131750594, charSequence)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(172.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            an anVar = this.d;
            if (anVar != null) {
                int i = nwb.Di;
                zq4 zq4Var = this.f;
                int i2 = zq4.w2;
                anVar.setEmojiColor(nwb.w0(i, zq4Var.H0));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
