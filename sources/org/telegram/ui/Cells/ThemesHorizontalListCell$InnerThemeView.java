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
    public nrd b;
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
        this.n = w50.e(context, 2131231996);
        textPaint.setTextSize(an.M(13.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(an.M(20.0f));
        addView(radioButton, tzg.d(22, 22.0f, 51, 27.0f, 75.0f, 0.0f, 0.0f));
    }

    public final void a() {
        int i;
        nrd nrdVar = this.b;
        if (nrdVar.W && nrdVar.c0 == ord.n) {
            i = -1;
        } else {
            i = nrdVar.U;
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
        nrd nrdVar2 = this.b;
        if (nrdVar2.Q != 0) {
            if (nrdVar2.R != 0) {
                int m2 = this.b.m();
                nrd nrdVar3 = this.b;
                zu7 zu7Var = new zu7(false, m2, nrdVar3.Q, nrdVar3.R, nrdVar3.S);
                zu7Var.U = an.M(6.0f);
                zu7Var.i();
                this.S = zu7Var;
                dArr = an.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{this.b.m(), this.b.Q});
                gradientDrawable.setCornerRadius(an.M(6.0f));
                this.S = gradientDrawable;
                dArr = an.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            }
        } else if (nrdVar2.T <= 0 && nrdVar2.c == null) {
            if (nrdVar2.m() != 0) {
                dArr = an.e3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            }
        } else {
            nrd nrdVar4 = this.b;
            Bitmap h1 = an.h1(an.M(76.0f), an.M(97.0f), nrdVar4.c, nrdVar4.b, nrdVar4.T);
            if (h1 != null) {
                this.S = new BitmapDrawable(h1);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(h1, tileMode, tileMode);
                this.U = bitmapShader;
                this.T.setShader(bitmapShader);
                int[] q = an.q(this.S);
                dArr = an.e3(Color.red(q[0]), Color.green(q[0]), Color.blue(q[0]));
            }
        }
        if (dArr != null && dArr[1] <= 0.10000000149011612d && dArr[2] >= 0.9599999785423279d) {
            this.V = true;
        } else {
            this.V = false;
        }
        if (this.b.m() == 0 && this.b.X && this.S == null) {
            zu7 P = ord.P(100, 200);
            this.S = P;
            P.U = an.M(6.0f);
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
        nrd nrdVar = this.b;
        if (nrdVar != null && nrdVar.b != null) {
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
                                this.b.c = l2f.d(substring).getAbsolutePath();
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
                                            if (queryParameter2.length() >= 13 && an.U1(queryParameter2.charAt(6))) {
                                                this.b.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() >= 20 && an.U1(queryParameter2.charAt(13))) {
                                                this.b.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() == 27 && an.U1(queryParameter2.charAt(20))) {
                                                this.b.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        String queryParameter3 = parse.getQueryParameter("rotation");
                                        if (!TextUtils.isEmpty(queryParameter3)) {
                                            this.b.y = Utilities.z(queryParameter3).intValue();
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    String queryParameter4 = parse.getQueryParameter("intensity");
                                    if (!TextUtils.isEmpty(queryParameter4)) {
                                        this.b.H = Utilities.z(queryParameter4).intValue();
                                    }
                                    nrd nrdVar2 = this.b;
                                    if (nrdVar2.H == 0) {
                                        nrdVar2.H = 50;
                                    }
                                }
                            } else if (str.startsWith("WPS")) {
                                this.b.T = i6 + i2;
                                z2 = true;
                                break;
                            } else {
                                int indexOf = str.indexOf(61);
                                if (indexOf != -1 && ((d = j9h.d(str.substring(0, indexOf))) == ord.la || d == ord.lb || d == ord.ye || d == ord.ze || d == ord.Ae || d == ord.Be)) {
                                    String substring2 = str.substring(indexOf + 1);
                                    if (substring2.length() > 0 && substring2.charAt(0) == '#') {
                                        try {
                                            intValue = Color.parseColor(substring2);
                                        } catch (Exception unused3) {
                                            intValue = Utilities.z(substring2).intValue();
                                        }
                                    } else {
                                        intValue = Utilities.z(substring2).intValue();
                                    }
                                    if (d == ord.la) {
                                        this.b.U = intValue;
                                    } else if (d == ord.lb) {
                                        this.b.V = intValue;
                                    } else if (d == ord.ye) {
                                        this.b.P = intValue;
                                    } else if (d == ord.ze) {
                                        this.b.Q = intValue;
                                    } else if (d == ord.Ae) {
                                        this.b.R = intValue;
                                    } else if (d == ord.Be) {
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
                mk4.g(th, true);
            }
            nrd nrdVar3 = this.b;
            if (nrdVar3.c != null && !nrdVar3.f && !new File(this.b.c).exists()) {
                if (!hashMap.containsKey(this.b)) {
                    nrd nrdVar4 = this.b;
                    hashMap.put(nrdVar4, nrdVar4.e);
                    ?? tLMethod = new TLMethod();
                    TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                    nrd nrdVar5 = this.b;
                    tL_inputWallPaperSlug.slug = nrdVar5.e;
                    tLMethod.wallpaper = tL_inputWallPaperSlug;
                    ConnectionsManager.getInstance(nrdVar5.I).sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                            int i8 = ThemesHorizontalListCell$InnerThemeView.f0;
                            final ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = ThemesHorizontalListCell$InnerThemeView.this;
                            an.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView2 = ThemesHorizontalListCell$InnerThemeView.this;
                                    HashMap hashMap2 = themesHorizontalListCell$InnerThemeView2.e0.k3;
                                    TLObject tLObject2 = tLObject;
                                    if (tLObject2 instanceof TLRPC.TL_wallPaper) {
                                        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                                        String t = hk4.t(null, wallPaper.document);
                                        if (!hashMap2.containsKey(t)) {
                                            hashMap2.put(t, themesHorizontalListCell$InnerThemeView2.b);
                                            hk4.I(themesHorizontalListCell$InnerThemeView2.b.I).a0(wallPaper.document, wallPaper, 1, 1);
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
        mrd i5 = this.b.i(false);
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
        nrd nrdVar = this.b;
        if (nrdVar.W && nrdVar.c0 == ord.n) {
            i3 = -1;
        } else {
            i3 = nrdVar.U;
        }
        this.x = ord.y(nrdVar, i4, i3);
        nrd nrdVar2 = this.b;
        this.y = ord.y(nrdVar2, i2, nrdVar2.n());
        nrd nrdVar3 = this.b;
        this.H = ord.y(nrdVar3, i, nrdVar3.m());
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
        nrd B0;
        boolean z;
        TLRPC.TL_theme tL_theme;
        super.onAttachedToWindow();
        f fVar = this.e0;
        if (fVar.q3 == 1) {
            B0 = ord.J;
        } else {
            B0 = ord.B0();
        }
        if (this.b == B0) {
            z = true;
        } else {
            z = false;
        }
        this.a.a(z, false);
        nrd nrdVar = this.b;
        if (nrdVar != null && (tL_theme = nrdVar.J) != null && !nrdVar.Y) {
            if (!fVar.k3.containsKey(hk4.t(null, tL_theme.document)) && !fVar.l3.containsKey(this.b)) {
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
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, qo6.M0(2131754834, null)));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(i5 + i4), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(148.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nrd nrdVar;
        if (this.e != null && (nrdVar = this.b) != null && (nrdVar.J == null || nrdVar.Y)) {
            f fVar = this.e0;
            if (fVar.q3 == 0) {
                int action = motionEvent.getAction();
                if (action == 0 || action == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    RectF rectF = this.c;
                    if (x > rectF.centerX() && y < rectF.centerY() - an.M(10.0f)) {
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
