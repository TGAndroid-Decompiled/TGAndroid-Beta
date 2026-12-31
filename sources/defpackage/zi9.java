package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class zi9 extends FrameLayout {
    public final byte a = 1;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public final Object f;

    public zi9(Context context, teb tebVar) {
        super(context);
        this.b = -1;
        int i = 0;
        this.c = 0;
        this.f = new jva(this, (byte) 21);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(imageView, -1, -1);
        View view = new View(context);
        view.setBackgroundColor(1677721600);
        addView(view, -1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pm.M(48.0f), 0, pm.M(48.0f));
        linearLayout.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131744181, null));
        textView.setTextSize(1, 20.0f);
        linearLayout.addView(textView, g2i.o(-2, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextColor(-1761607681);
        textView2.setText(rf6.M0(2131744178, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, g2i.k(68.0f, 8.0f, 68.0f, 36.0f, -2, -2));
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        arrayList.add(new w8b(context, 2131624244, rf6.M0(2131744185, null), rf6.M0(2131744184, null)));
        arrayList.add(new w8b(context, 2131624246, rf6.M0(2131744180, null), rf6.M0(2131744179, null)));
        arrayList.add(new w8b(context, 2131624243, rf6.M0(2131744187, null), rf6.M0(2131744186, null)));
        arrayList.add(new w8b(context, 2131624245, rf6.M0(2131744183, null), rf6.M0(2131744182, null)));
        int measuredWidth = tebVar.getMeasuredWidth() - pm.M(100.0f);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            w8b w8bVar = (w8b) obj;
            TextPaint textPaint = w8bVar.e;
            String str = w8bVar.a;
            int length = str.length();
            Rect rect = w8bVar.r;
            textPaint.getTextBounds(str, 0, length, rect);
            int width = rect.width();
            TextPaint textPaint2 = w8bVar.f;
            String str2 = w8bVar.b;
            textPaint2.getTextBounds(str2, 0, str2.length(), rect);
            int max = Math.max(width, rect.width()) + pm.M(8.0f) + pm.M(88.0f);
            if (max > measuredWidth) {
                measuredWidth = max;
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(pm.M(8.0f) + measuredWidth > tebVar.getMeasuredWidth() ? tebVar.getMeasuredWidth() - pm.M(8.0f) : measuredWidth, pm.M(64.0f));
        layoutParams.setMargins(0, pm.M(5.0f), 0, pm.M(5.0f));
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            linearLayout.addView((w8b) obj2, layoutParams);
        }
        TextView textView3 = new TextView(context);
        textView3.setTextColor(-1);
        textView3.setTypeface(pm.o());
        textView3.setText(rf6.M0(2131744188, null));
        textView3.setTextSize(1, 14.0f);
        linearLayout.addView(textView3, g2i.k(0.0f, 73.0f, 0.0f, 0.0f, -2, -2));
        addView(linearLayout, g2i.e(-1, -2, 17));
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), pm.l2(12.0f, 10, tebVar));
        bitmapDrawable.setColorFilter(new PorterDuffColorFilter(-587202560, PorterDuff.Mode.DST_OVER));
        imageView.setImageDrawable(bitmapDrawable);
        getViewTreeObserver().addOnGlobalLayoutListener(new v8b(this, textView3, tebVar, textView2));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e = ofFloat;
        if (z) {
            ofFloat.setStartDelay(50L);
        }
        ((ValueAnimator) this.e).setDuration(350L);
        ((ValueAnimator) this.e).setInterpolator(new AccelerateDecelerateInterpolator());
        ((ValueAnimator) this.e).getCurrentPlayTime();
        ((ValueAnimator) this.e).addListener(new msa(this, (byte) 8));
        ((ValueAnimator) this.e).addUpdateListener(new f2a(this, (byte) 28));
        ((ValueAnimator) this.e).start();
        pm.i3((jva) this.f, (((w8b) ((ArrayList) this.d).get(this.c)).c.n() << 1) + 100);
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.d;
        pm.r((jva) this.f);
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        int i = this.b;
        if (i != -1) {
            w8b w8bVar = (w8b) arrayList.get(i);
            a79 a79Var = w8bVar.c;
            a79Var.I(0);
            a79Var.stop();
            w8bVar.n = 0.0f;
            w8bVar.invalidate();
        }
        w8b w8bVar2 = (w8b) arrayList.get(this.c);
        a79 a79Var2 = w8bVar2.c;
        a79Var2.I(0);
        a79Var2.stop();
        w8bVar2.n = 0.0f;
        w8bVar2.invalidate();
        c();
    }

    public final void c() {
        int i = this.c + 1;
        this.c = i;
        ArrayList arrayList = (ArrayList) this.d;
        if (i >= arrayList.size()) {
            this.c = 0;
        }
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 >= arrayList.size()) {
            this.b = 0;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                int u0 = ave.u0(ave.b5, (wue) this.e);
                Paint paint = (Paint) this.d;
                if (paint.getShader() == null || this.b != u0 || this.c != getHeight()) {
                    this.b = u0;
                    this.c = getHeight();
                    int alpha = Color.alpha(u0);
                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(24.0f), new int[]{en2.p(u0, 0), en2.p(u0, (alpha * 153) / 255), en2.p(u0, (alpha * 230) / 255), u0}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
                }
                paint.setAlpha((int) (((float[]) this.f)[0] * 255.0f));
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public zi9(Context context, wue wueVar, float[] fArr) {
        super(context);
        this.e = wueVar;
        this.f = fArr;
        this.d = new Paint();
        setWillNotDraw(false);
    }
}
