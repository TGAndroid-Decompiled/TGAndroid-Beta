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
import org.telegram.tgnet.TLRPC;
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
    public zie b;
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
        this.n = h50.e(context, 2131231996);
        textPaint.setTextSize(nm.M(13.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(nm.M(20.0f));
        addView(radioButton, nqh.d(22, 22.0f, 51, 27.0f, 75.0f, 0.0f, 0.0f));
    }

    public final void a() {
        int i;
        zie zieVar = this.b;
        if (zieVar.W && zieVar.c0 == aje.n) {
            i = -1;
        } else {
            i = zieVar.U;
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
        zie zieVar2 = this.b;
        if (zieVar2.Q != 0) {
            if (zieVar2.R != 0) {
                int m2 = this.b.m();
                zie zieVar3 = this.b;
                wn7 wn7Var = new wn7(false, m2, zieVar3.Q, zieVar3.R, zieVar3.S);
                wn7Var.U = nm.M(6.0f);
                wn7Var.i();
                this.S = wn7Var;
                dArr = nm.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{this.b.m(), this.b.Q});
                gradientDrawable.setCornerRadius(nm.M(6.0f));
                this.S = gradientDrawable;
                dArr = nm.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            }
        } else if (zieVar2.T <= 0 && zieVar2.c == null) {
            if (zieVar2.m() != 0) {
                dArr = nm.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            }
        } else {
            zie zieVar4 = this.b;
            Bitmap h1 = nm.h1(nm.M(76.0f), nm.M(97.0f), zieVar4.c, zieVar4.b, zieVar4.T);
            if (h1 != null) {
                this.S = new BitmapDrawable(h1);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(h1, tileMode, tileMode);
                this.U = bitmapShader;
                this.T.setShader(bitmapShader);
                int[] q = nm.q(this.S);
                dArr = nm.e3(Color.red(q[0]), Color.green(q[0]), Color.blue(q[0]));
            }
        }
        if (dArr != null && dArr[1] <= 0.10000000149011612d && dArr[2] >= 0.9599999785423279d) {
            this.V = true;
        } else {
            this.V = false;
        }
        if (this.b.m() == 0 && this.b.X && this.S == null) {
            wn7 P = aje.P(100, 200);
            this.S = P;
            P.U = nm.M(6.0f);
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
        zie zieVar = this.b;
        if (zieVar != null && zieVar.b != null) {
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
                                this.b.c = wsf.d(substring).getAbsolutePath();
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
                                            if (queryParameter2.length() >= 13 && nm.U1(queryParameter2.charAt(6))) {
                                                this.b.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() >= 20 && nm.U1(queryParameter2.charAt(13))) {
                                                this.b.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() == 27 && nm.U1(queryParameter2.charAt(20))) {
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
                                    zie zieVar2 = this.b;
                                    if (zieVar2.H == 0) {
                                        zieVar2.H = 50;
                                    }
                                }
                            } else if (str.startsWith("WPS")) {
                                this.b.T = i6 + i2;
                                z2 = true;
                                break;
                            } else {
                                int indexOf = str.indexOf(61);
                                if (indexOf != -1 && ((d = g0i.d(str.substring(0, indexOf))) == aje.la || d == aje.lb || d == aje.ye || d == aje.ze || d == aje.Ae || d == aje.Be)) {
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
                                    if (d == aje.la) {
                                        this.b.U = intValue;
                                    } else if (d == aje.lb) {
                                        this.b.V = intValue;
                                    } else if (d == aje.ye) {
                                        this.b.P = intValue;
                                    } else if (d == aje.ze) {
                                        this.b.Q = intValue;
                                    } else if (d == aje.Ae) {
                                        this.b.R = intValue;
                                    } else if (d == aje.Be) {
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
                tg4.g(th, true);
            }
            zie zieVar3 = this.b;
            if (zieVar3.c != null && !zieVar3.f && !new File(this.b.c).exists()) {
                if (!hashMap.containsKey(this.b)) {
                    zie zieVar4 = this.b;
                    hashMap.put(zieVar4, zieVar4.e);
                    ?? tLMethod = new TLMethod();
                    ?? tLObject = new TLObject();
                    zie zieVar5 = this.b;
                    tLObject.slug = zieVar5.e;
                    tLMethod.wallpaper = tLObject;
                    ConnectionsManager.getInstance(zieVar5.I).sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error) {
                            int i8 = ThemesHorizontalListCell$InnerThemeView.f0;
                            final ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = ThemesHorizontalListCell$InnerThemeView.this;
                            nm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView2 = ThemesHorizontalListCell$InnerThemeView.this;
                                    HashMap hashMap2 = themesHorizontalListCell$InnerThemeView2.e0.k3;
                                    TLObject tLObject3 = tLObject2;
                                    if (tLObject3 instanceof w1d) {
                                        s1d s1dVar = (s1d) tLObject3;
                                        String t = og4.t(null, s1dVar.document);
                                        if (!hashMap2.containsKey(t)) {
                                            hashMap2.put(t, themesHorizontalListCell$InnerThemeView2.b);
                                            og4.I(themesHorizontalListCell$InnerThemeView2.b.I).a0(s1dVar.document, s1dVar, 1, 1);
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
        yie i5 = this.b.i(false);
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
        zie zieVar = this.b;
        if (zieVar.W && zieVar.c0 == aje.n) {
            i3 = -1;
        } else {
            i3 = zieVar.U;
        }
        this.x = aje.y(zieVar, i4, i3);
        zie zieVar2 = this.b;
        this.y = aje.y(zieVar2, i2, zieVar2.n());
        zie zieVar3 = this.b;
        this.H = aje.y(zieVar3, i, zieVar3.m());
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
        zie B0;
        boolean z;
        TLRPC.TL_theme tL_theme;
        super.onAttachedToWindow();
        f fVar = this.e0;
        if (fVar.q3 == 1) {
            B0 = aje.J;
        } else {
            B0 = aje.B0();
        }
        if (this.b == B0) {
            z = true;
        } else {
            z = false;
        }
        this.a.a(z, false);
        zie zieVar = this.b;
        if (zieVar != null && (tL_theme = zieVar.J) != null && !zieVar.Y) {
            if (!fVar.k3.containsKey(og4.t(null, tL_theme.document)) && !fVar.l3.containsKey(this.b)) {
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
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, ki6.M0(2131754834, null)));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(i5 + i4), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(148.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zie zieVar;
        if (this.e != null && (zieVar = this.b) != null && (zieVar.J == null || zieVar.Y)) {
            f fVar = this.e0;
            if (fVar.q3 == 0) {
                int action = motionEvent.getAction();
                if (action == 0 || action == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    RectF rectF = this.c;
                    if (x > rectF.centerX() && y < rectF.centerY() - nm.M(10.0f)) {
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
