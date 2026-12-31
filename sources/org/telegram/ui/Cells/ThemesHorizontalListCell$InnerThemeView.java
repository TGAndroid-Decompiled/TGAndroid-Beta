package org.telegram.ui.Cells;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;
public class ThemesHorizontalListCell$InnerThemeView extends FrameLayout {
    public static final int f0 = 0;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public ObjectAnimator P;
    public float Q;
    public final ArgbEvaluator R;
    public Drawable S;
    public final Paint T;
    public BitmapShader U;
    public boolean V;
    public final Matrix W;
    public final RadioButton a;
    public Drawable a0;
    public zue b;
    public int b0;
    public final RectF c;
    public long c0;
    public final Paint d;
    public boolean d0;
    public Drawable e;
    public final f e0;
    public final TextPaint f;
    public final Drawable h;
    public final Drawable n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public int y;

    public ThemesHorizontalListCell$InnerThemeView(f fVar, Context context) {
        super(context);
        this.e0 = fVar;
        this.c = new RectF();
        this.d = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.R = new ArgbEvaluator();
        this.T = new Paint(3);
        this.W = new Matrix();
        setWillNotDraw(false);
        this.h = context.getResources().getDrawable(2131231995).mutate();
        this.n = c50.e(context, 2131231996);
        textPaint.setTextSize(pm.M(13.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(pm.M(20.0f));
        addView(radioButton, g2i.d(22, 22.0f, 51, 27.0f, 75.0f, 0.0f, 0.0f));
    }

    public final void a() {
        int i;
        zue zueVar = this.b;
        if (zueVar.W && zueVar.c0 == ave.n) {
            i = -1;
        } else {
            i = zueVar.U;
        }
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.h.setColorFilter(new PorterDuffColorFilter(i, mode));
        this.n.setColorFilter(new PorterDuffColorFilter(this.b.n(), mode));
        double[] dArr = null;
        if (this.b.b == null) {
            d(false);
            this.e = null;
        } else {
            this.e = getResources().getDrawable(2131232608).mutate();
            int m = this.b.m();
            this.H = m;
            this.M = m;
        }
        this.U = null;
        this.S = null;
        zue zueVar2 = this.b;
        if (zueVar2.Q != 0) {
            if (zueVar2.R != 0) {
                int m2 = this.b.m();
                zue zueVar3 = this.b;
                vk7 vk7Var = new vk7(false, m2, zueVar3.Q, zueVar3.R, zueVar3.S);
                vk7Var.U = pm.M(6.0f);
                vk7Var.i();
                this.S = vk7Var;
                dArr = pm.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{this.b.m(), this.b.Q});
                gradientDrawable.setCornerRadius(pm.M(6.0f));
                this.S = gradientDrawable;
                dArr = pm.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            }
        } else if (zueVar2.T <= 0 && zueVar2.c == null) {
            if (zueVar2.m() != 0) {
                dArr = pm.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            }
        } else {
            zue zueVar4 = this.b;
            Bitmap h1 = pm.h1(pm.M(76.0f), pm.M(97.0f), zueVar4.c, zueVar4.b, zueVar4.T);
            if (h1 != null) {
                this.S = new BitmapDrawable(h1);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(h1, tileMode, tileMode);
                this.U = bitmapShader;
                this.T.setShader(bitmapShader);
                int[] q = pm.q(this.S);
                dArr = pm.e3(Color.red(q[0]), Color.green(q[0]), Color.blue(q[0]));
            }
        }
        if (dArr != null && dArr[1] <= 0.10000000149011612d && dArr[2] >= 0.9599999785423279d) {
            this.V = true;
        } else {
            this.V = false;
        }
        if (this.b.m() == 0 && this.b.X && this.S == null) {
            vk7 P = ave.P(100, 200);
            this.S = P;
            P.U = pm.M(6.0f);
            P.i();
        }
        invalidate();
    }

    public final int b(int i, int i2) {
        float f = this.Q;
        if (f == 1.0f) {
            return i2;
        }
        return ((Integer) this.R.evaluate(f, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public final boolean c() {
        int d;
        int intValue;
        String[] split;
        HashMap hashMap = this.e0.l3;
        zue zueVar = this.b;
        if (zueVar != null && zueVar.b != null) {
            boolean z = true;
            try {
                FileInputStream fileInputStream = new FileInputStream(new File(this.b.b));
                int i = 0;
                boolean z2 = false;
                while (true) {
                    int read = fileInputStream.read(f.t3);
                    if (read == -1) {
                        break;
                    }
                    int i2 = i;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        if (i3 >= read) {
                            break;
                        }
                        byte[] bArr = f.t3;
                        if (bArr[i3] == 10) {
                            int i5 = i3 - i4;
                            int i6 = i5 + 1;
                            String str = new String(bArr, i4, i5, "UTF-8");
                            if (str.startsWith("WLS=")) {
                                String substring = str.substring(4);
                                Uri parse = Uri.parse(substring);
                                this.b.e = parse.getQueryParameter("slug");
                                this.b.c = k4g.d(substring).getAbsolutePath();
                                String queryParameter = parse.getQueryParameter("mode");
                                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 >= split.length) {
                                            break;
                                        } else if ("blur".equals(split[i7])) {
                                            this.b.h = z;
                                            break;
                                        } else {
                                            i7++;
                                        }
                                    }
                                }
                                if (!TextUtils.isEmpty(parse.getQueryParameter("pattern"))) {
                                    try {
                                        String queryParameter2 = parse.getQueryParameter("bg_color");
                                        if (!TextUtils.isEmpty(queryParameter2)) {
                                            this.b.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                            if (queryParameter2.length() >= 13 && pm.U1(queryParameter2.charAt(6))) {
                                                this.b.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() >= 20 && pm.U1(queryParameter2.charAt(13))) {
                                                this.b.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() == 27 && pm.U1(queryParameter2.charAt(20))) {
                                                this.b.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        String queryParameter3 = parse.getQueryParameter("rotation");
                                        if (!TextUtils.isEmpty(queryParameter3)) {
                                            this.b.y = Utilities.A(queryParameter3).intValue();
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    String queryParameter4 = parse.getQueryParameter("intensity");
                                    if (!TextUtils.isEmpty(queryParameter4)) {
                                        this.b.H = Utilities.A(queryParameter4).intValue();
                                    }
                                    zue zueVar2 = this.b;
                                    if (zueVar2.H == 0) {
                                        zueVar2.H = 50;
                                    }
                                }
                            } else if (str.startsWith("WPS")) {
                                this.b.T = i6 + i2;
                                z2 = true;
                                break;
                            } else {
                                int indexOf = str.indexOf(61);
                                if (indexOf != -1 && ((d = vci.d(str.substring(0, indexOf))) == ave.la || d == ave.lb || d == ave.ye || d == ave.ze || d == ave.Ae || d == ave.Be)) {
                                    String substring2 = str.substring(indexOf + 1);
                                    if (substring2.length() > 0 && substring2.charAt(0) == '#') {
                                        try {
                                            intValue = Color.parseColor(substring2);
                                        } catch (Exception unused3) {
                                            intValue = Utilities.A(substring2).intValue();
                                        }
                                    } else {
                                        intValue = Utilities.A(substring2).intValue();
                                    }
                                    if (d == ave.la) {
                                        this.b.U = intValue;
                                    } else if (d == ave.lb) {
                                        this.b.V = intValue;
                                    } else if (d == ave.ye) {
                                        this.b.P = intValue;
                                    } else if (d == ave.ze) {
                                        this.b.Q = intValue;
                                    } else if (d == ave.Ae) {
                                        this.b.R = intValue;
                                    } else if (d == ave.Be) {
                                        this.b.S = intValue;
                                    }
                                }
                            }
                            i4 += i6;
                            i2 += i6;
                        }
                        i3++;
                        z = true;
                    }
                    if (z2 || i == i2) {
                        break;
                    }
                    fileInputStream.getChannel().position(i2);
                    i = i2;
                    z = true;
                }
                fileInputStream.close();
            } catch (Throwable th) {
                qe4.g(th, true);
            }
            zue zueVar3 = this.b;
            if (zueVar3.c != null && !zueVar3.f && !new File(this.b.c).exists()) {
                if (!hashMap.containsKey(this.b)) {
                    zue zueVar4 = this.b;
                    hashMap.put(zueVar4, zueVar4.e);
                    ?? tLMethod = new TLMethod();
                    ?? tLObject = new TLObject();
                    zue zueVar5 = this.b;
                    tLObject.slug = zueVar5.e;
                    tLMethod.wallpaper = tLObject;
                    ConnectionsManager.getInstance(zueVar5.I).sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject2, jxb jxbVar) {
                            int i8 = ThemesHorizontalListCell$InnerThemeView.f0;
                            final ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = ThemesHorizontalListCell$InnerThemeView.this;
                            pm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView2 = ThemesHorizontalListCell$InnerThemeView.this;
                                    HashMap hashMap2 = themesHorizontalListCell$InnerThemeView2.e0.k3;
                                    TLObject tLObject3 = tLObject2;
                                    if (tLObject3 instanceof mbd) {
                                        ibd ibdVar = (ibd) tLObject3;
                                        String t = le4.t(null, ibdVar.document);
                                        if (!hashMap2.containsKey(t)) {
                                            hashMap2.put(t, themesHorizontalListCell$InnerThemeView2.b);
                                            le4.I(themesHorizontalListCell$InnerThemeView2.b.I).a0(ibdVar.document, ibdVar, 1, 1);
                                            return;
                                        }
                                        return;
                                    }
                                    themesHorizontalListCell$InnerThemeView2.b.f = true;
                                }
                            });
                        }
                    });
                    return false;
                }
                return false;
            }
            this.b.X = true;
            return true;
        }
        return false;
    }

    public final void d(boolean z) {
        int i;
        int i2;
        int i3;
        this.K = this.x;
        this.L = this.y;
        this.M = this.H;
        this.N = this.I;
        int i4 = 0;
        yue i5 = this.b.i(false);
        if (i5 != null) {
            i4 = i5.c;
            i2 = i5.e;
            if (i2 == 0) {
                i2 = i4;
            }
            i = (int) i5.j;
            if (i == 0) {
                i = i4;
            }
        } else {
            i = 0;
            i2 = 0;
        }
        zue zueVar = this.b;
        if (zueVar.W && zueVar.c0 == ave.n) {
            i3 = -1;
        } else {
            i3 = zueVar.U;
        }
        this.x = ave.y(zueVar, i4, i3);
        zue zueVar2 = this.b;
        this.y = ave.y(zueVar2, i2, zueVar2.n());
        zue zueVar3 = this.b;
        this.H = ave.y(zueVar3, i, zueVar3.m());
        this.I = this.y;
        this.J = this.b.c0;
        ObjectAnimator objectAnimator = this.P;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (z) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "accentState", 0.0f, 1.0f);
            this.P = ofFloat;
            ofFloat.setDuration(200L);
            this.P.start();
            return;
        }
        setAccentState(1.0f);
    }

    public float getAccentState() {
        return this.Q;
    }

    @Override
    public final void onAttachedToWindow() {
        zue B0;
        boolean z;
        c1d c1dVar;
        super.onAttachedToWindow();
        f fVar = this.e0;
        if (fVar.q3 == 1) {
            B0 = ave.J;
        } else {
            B0 = ave.B0();
        }
        if (this.b == B0) {
            z = true;
        } else {
            z = false;
        }
        this.a.a(z, false);
        zue zueVar = this.b;
        if (zueVar != null && (c1dVar = zueVar.J) != null && !zueVar.Y) {
            if (!fVar.k3.containsKey(le4.t(null, c1dVar.document)) && !fVar.l3.containsKey(this.b)) {
                this.b.Y = true;
                this.w = 0.0f;
                c();
                a();
            }
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Cells.ThemesHorizontalListCell$InnerThemeView.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String l = this.b.l();
        if (l.toLowerCase().endsWith(".attheme")) {
            l = l.substring(0, l.lastIndexOf(46));
        }
        accessibilityNodeInfo.setText(l);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        accessibilityNodeInfo.setChecked(this.a.f);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, rf6.M0(2131754834, null)));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 22;
        if (this.r) {
            i3 = 22;
        } else {
            i3 = 15;
        }
        int i5 = i3 + 76;
        if (!this.s) {
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(i5 + i4), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(148.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zue zueVar;
        if (this.e != null && (zueVar = this.b) != null && (zueVar.J == null || zueVar.Y)) {
            f fVar = this.e0;
            if (fVar.q3 == 0) {
                int action = motionEvent.getAction();
                if (action == 0 || action == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    RectF rectF = this.c;
                    if (x > rectF.centerX() && y < rectF.centerY() - pm.M(10.0f)) {
                        if (action == 0) {
                            this.d0 = true;
                        } else {
                            try {
                                performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            fVar.L1(this.b);
                        }
                    }
                    if (action == 1) {
                        this.d0 = false;
                    }
                }
                return this.d0;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentState(float f) {
        this.Q = f;
        this.O = true;
        invalidate();
    }
}
