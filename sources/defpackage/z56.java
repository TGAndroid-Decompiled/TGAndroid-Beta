package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class z56 extends FrameLayout {
    public final byte a;
    public final Object b;

    public z56(mqa mqaVar, Context context) {
        super(context);
        this.a = (byte) 25;
        this.b = mqaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                Typeface typeface = ol.a;
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    getChildAt(i).dispatchApplyWindowInsets(windowInsets);
                }
                return windowInsets;
            default:
                return super.dispatchApplyWindowInsets(windowInsets);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int[] iArr;
        float f;
        Canvas canvas2;
        ld2 ld2Var;
        er5 er5Var;
        ImageReceiver imageReceiver;
        float f2;
        float f3;
        float max;
        Canvas canvas3 = canvas;
        byte b = this.a;
        float f4 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
                View view = launchActivity.F0;
                if (view != null && view.getBackground() != null) {
                    int[] iArr2 = launchActivity.y1;
                    if (iArr2 == null) {
                        iArr2 = new int[2];
                        launchActivity.y1 = iArr2;
                    }
                    launchActivity.F0.getLocationInWindow(iArr2);
                    int[] iArr3 = launchActivity.y1;
                    int i = iArr3[0];
                    int i2 = iArr3[1];
                    getLocationInWindow(iArr3);
                    int i3 = i2 - launchActivity.y1[1];
                    canvas3.save();
                    canvas3.translate(i - iArr[0], i3);
                    launchActivity.F0.getBackground().draw(canvas3);
                    canvas3.restore();
                    return;
                }
                return;
            case 2:
                en6 en6Var = (en6) obj;
                int i4 = wtb.a7;
                int themedColor = en6Var.getThemedColor(i4);
                int i5 = wtb.d6;
                int themedColor2 = en6Var.getThemedColor(i5);
                hoc hocVar = en6Var.c;
                if (hocVar != null) {
                    f = hocVar.o(en6Var.w ? 1 : 0);
                } else {
                    f = 1.0f;
                }
                int f5 = lo2.f(f, themedColor, themedColor2);
                int i6 = en6Var.Q;
                if (i6 != 0) {
                    canvas3.drawRect(0.0f, 0.0f, i6, getHeight(), wtb.l0(f5));
                }
                if (en6Var.R != 0) {
                    canvas.drawRect(getWidth() - en6Var.R, 0.0f, getWidth(), getHeight(), wtb.l0(f5));
                }
                super.dispatchDraw(canvas);
                en6Var.d0();
                x25 x25Var = en6Var.W;
                int themedColor3 = en6Var.getThemedColor(i4);
                int themedColor4 = en6Var.getThemedColor(i5);
                hoc hocVar2 = en6Var.c;
                if (hocVar2 != null) {
                    f4 = hocVar2.o(en6Var.w ? 1 : 0);
                }
                x25Var.a(lo2.f(f4, themedColor3, themedColor4));
                bn6 bn6Var = en6Var.L;
                if (bn6Var != null) {
                    bn6Var.invalidate();
                    return;
                }
                return;
            case 18:
                vz9 vz9Var = (vz9) obj;
                if (vz9Var.r > 0.0f && vz9Var.e != null) {
                    vz9Var.f.reset();
                    float width = getWidth() / vz9Var.c.getWidth();
                    vz9Var.f.postScale(width, width);
                    vz9Var.d.setLocalMatrix(vz9Var.f);
                    vz9Var.e.setAlpha((int) (vz9Var.r * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), vz9Var.e);
                } else {
                    canvas2 = canvas;
                }
                super.dispatchDraw(canvas);
                Drawable drawable = vz9Var.F;
                if (drawable != null) {
                    drawable.setAlpha((int) (vz9Var.r * 255.0f));
                    canvas2.save();
                    float f6 = vz9Var.I;
                    float f7 = vz9Var.H;
                    float f8 = vz9Var.r;
                    canvas2.translate((f7 * f8) + f6, (0.0f * f8) + vz9Var.J);
                    float S1 = ol.S1(ol.S1(Math.min(vz9Var.K, vz9Var.L), Math.max(vz9Var.K, vz9Var.L), 0.75f), 1.0f, vz9Var.r);
                    canvas2.scale(S1, S1, ((vz9Var.F.getBounds().width() / 2.0f) * vz9Var.K) + (-vz9Var.I) + vz9Var.F.getBounds().left, ((vz9Var.F.getBounds().height() / 2.0f) * vz9Var.L) + (-vz9Var.J) + vz9Var.F.getBounds().top);
                    gm0 gm0Var = vz9Var.G;
                    if (gm0Var != null) {
                        gm0Var.setAlpha((int) (vz9Var.r * 255.0f));
                        vz9Var.G.draw(canvas2);
                    }
                    vz9Var.F.draw(canvas2);
                    canvas2.restore();
                    return;
                }
                return;
            case 20:
                u3a u3aVar = (u3a) obj;
                if (u3aVar.s > 0.0f && u3aVar.n != null) {
                    u3aVar.r.reset();
                    float width2 = getWidth() / u3aVar.f.getWidth();
                    u3aVar.r.postScale(width2, width2);
                    u3aVar.h.setLocalMatrix(u3aVar.r);
                    u3aVar.n.setAlpha((int) (u3aVar.s * 255.0f));
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight(), u3aVar.n);
                }
                if (u3aVar.X && (ld2Var = u3aVar.P) != null) {
                    ld2Var.setVisibility(4);
                    u3aVar.X = false;
                }
                super.dispatchDraw(canvas);
                return;
            case 21:
                m5a m5aVar = (m5a) obj;
                ImageReceiver imageReceiver2 = m5aVar.b;
                Rect rect = m5aVar.e;
                x6a x6aVar = m5aVar.Q;
                g6a g6aVar = m5aVar.a;
                if (m5aVar.n != null && m5aVar.r != null) {
                    canvas3.save();
                    canvas3.scale(12.0f, 12.0f);
                    m5aVar.r.setAlpha((int) (m5aVar.J * 255.0f));
                    canvas3.drawBitmap(m5aVar.n, 0.0f, 0.0f, m5aVar.r);
                    canvas3.restore();
                }
                super.dispatchDraw(canvas);
                if (g6aVar != null) {
                    Drawable drawable2 = g6aVar.F;
                    if (drawable2 != null) {
                        if (m5aVar.y) {
                            f3 = 2.0f;
                            f2 = 255.0f;
                            drawable2.setColorFilter(new PorterDuffColorFilter(lo2.f(m5aVar.J, x6aVar.o1, x6aVar.g1), PorterDuff.Mode.MULTIPLY));
                        } else {
                            f2 = 255.0f;
                            f3 = 2.0f;
                            drawable2.setColorFilter(x6aVar.l1);
                        }
                        drawable2.setAlpha((int) ((1.0f - m5aVar.J) * f2));
                        RectF rectF = ol.P;
                        rectF.set(rect);
                        float f9 = g6aVar.O;
                        if (f9 == 0.0f && g6aVar.T <= 0.0f) {
                            max = 1.0f;
                        } else {
                            max = (((1.0f - Math.max(g6aVar.T * 0.8f, f9)) * 0.2f) + 0.8f) * 1.0f;
                        }
                        Rect rect2 = ol.Q;
                        rect2.set((int) (rectF.centerX() - ((rectF.width() / f3) * max)), (int) (rectF.centerY() - ((rectF.height() / f3) * max)), (int) (((rectF.width() / f3) * max) + rectF.centerX()), (int) (((rectF.height() / f3) * max) + rectF.centerY()));
                        float f10 = 1.0f - ((1.0f - m5aVar.J) * (1.0f - g6aVar.P));
                        canvas3.save();
                        if (f10 < 1.0f) {
                            canvas3.translate(rect2.left, rect2.top);
                            canvas3.scale(1.0f, f10, 0.0f, 0.0f);
                            canvas3.skew((1.0f - f10) * (1.0f - ((g6aVar.Q * f3) / 8.0f)), 0.0f);
                            canvas3.translate(-rect2.left, -rect2.top);
                        }
                        canvas3.clipRect(0.0f, 0.0f, getWidth(), (m5aVar.J * ol.M(45.0f)) + m5aVar.G);
                        drawable2.setBounds(rect2);
                        drawable2.draw(canvas3);
                        canvas3.restore();
                        int i7 = g6aVar.Q;
                        if (i7 == 0) {
                            rect2.offset(ol.M(f10 * 8.0f), 0);
                        } else if (i7 == 1) {
                            rect2.offset(ol.M(f10 * 4.0f), 0);
                        } else if (i7 == 6) {
                            rect2.offset(-ol.M(f10 * (-4.0f)), 0);
                        } else if (i7 == 7) {
                            rect2.offset(ol.M(f10 * (-8.0f)), 0);
                        }
                        er5Var = null;
                        canvas3.saveLayerAlpha(rect2.left, rect2.top, rect2.right, rect2.bottom, (int) ((1.0f - m5aVar.J) * f2), 31);
                        canvas3 = canvas3;
                        canvas3.clipRect(rect2);
                        canvas3.translate((int) (x6aVar.b0.getX() + x6aVar.p0.getX() + m5aVar.E), x6aVar.b0.getY() + ((int) x6aVar.p0.getY()) + m5aVar.F);
                        x6aVar.p0.draw(canvas3);
                        canvas3.restore();
                    } else {
                        er5Var = null;
                        if (g6aVar.s && (imageReceiver = g6aVar.h) != null) {
                            imageReceiver.setAlpha(1.0f - m5aVar.J);
                            g6aVar.h.j0(rect);
                            g6aVar.h.h(canvas3, null);
                        }
                    }
                } else {
                    er5Var = null;
                }
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(m5aVar.J);
                    imageReceiver2.j0(rect);
                    imageReceiver2.h(canvas3, er5Var);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 5:
                if (motionEvent.getActionMasked() == 8) {
                    for (uc4 uc4Var : ((wq7) this.b).Z) {
                        uc4Var.a.e();
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            default:
                return super.dispatchGenericMotionEvent(motionEvent);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                for (uc4 uc4Var : ((wq7) obj).Z) {
                    uc4Var.a.e();
                }
                return super.dispatchKeyEvent(keyEvent);
            case 22:
                ky1 ky1Var = (ky1) obj;
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && ky1Var.isShowing()) {
                    ky1Var.dismiss();
                }
                return super.dispatchKeyEvent(keyEvent);
            default:
                return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((vz9) obj).onBackPressed();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
            case 19:
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
            case 20:
                if (keyEvent != null && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    ((u3a) obj).dismiss();
                    return true;
                }
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nna[] nnaVarArr;
        nna nnaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                cq6 cq6Var = (cq6) obj;
                bq6 bq6Var = cq6Var.S;
                if (bq6Var != null && (nnaVar = (nnaVarArr = bq6Var.n0)[0]) != null && nnaVar.h.getFastScroll() != null && nnaVarArr[0].h.getFastScroll().n) {
                    return cq6Var.S.I(motionEvent);
                }
                bq6 bq6Var2 = cq6Var.S;
                if (bq6Var2 != null && bq6Var2.A(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 5:
                wq7 wq7Var = (wq7) obj;
                for (uc4 uc4Var : wq7Var.Z) {
                    uc4Var.a.e();
                }
                wq7Var.b0.d(motionEvent.getDownTime());
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                mqa mqaVar = (mqa) obj;
                if (motionEvent.getActionMasked() == 0 && (mqaVar.e0 || motionEvent.getY() >= mqaVar.b0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((e5b) obj).u0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r10, android.view.View r11, long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z56.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onAttachedToWindow();
                ol.e3(((bo6) obj).r0, 500L);
                return;
            case 21:
                super.onAttachedToWindow();
                ImageReceiver imageReceiver = ((m5a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.I();
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        switch (this.a) {
            case 21:
                return;
            default:
                super.onConfigurationChanged(configuration);
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                super.onDetachedFromWindow();
                ol.r(((bo6) obj).r0);
                return;
            case 21:
                super.onDetachedFromWindow();
                ImageReceiver imageReceiver = ((m5a) obj).b;
                if (imageReceiver != null) {
                    imageReceiver.K();
                    return;
                }
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        z56 z56Var;
        cs6 cs6Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ve8 ve8Var = (ve8) obj;
                Rect rect = ve8Var.G0;
                Rect rect2 = ve8Var.F0;
                Paint paint = ve8Var.H0;
                fsa fsaVar = ve8Var.x0;
                Bitmap bitmap = ve8Var.C0;
                if (ve8Var.B0 != null) {
                    canvas.save();
                    float d = ve8Var.w0.d(ve8Var.v0);
                    canvas.scale(1.0f - (d * 2.0f), 1.0f, fsaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ig4.z(1.0f, d, d * 4.0f, 0.25f));
                    float d2 = ve8Var.A0.d(ve8Var.z0);
                    if (!ve8Var.z0) {
                        canvas.save();
                        paint.setAlpha((int) ((1.0f - d2) * 255.0f));
                        if (bitmap != null) {
                            canvas.translate(z56Var.getWidth() / 2.0f, z56Var.getHeight() / 2.0f);
                            canvas.rotate(ve8Var.y0);
                            float max = Math.max(fsaVar.a / bitmap.getWidth(), fsaVar.b / bitmap.getHeight());
                            canvas.scale(max, max);
                            if (ve8Var.J0 != null) {
                                canvas.rotate(-ve8Var.getOrientation());
                                int contentWidth = ve8Var.getContentWidth();
                                int contentHeight = ve8Var.getContentHeight();
                                if (((ve8Var.getOrientation() + ve8Var.J0.k) / 90) % 2 == 1) {
                                    contentWidth = ve8Var.getContentHeight();
                                    contentHeight = ve8Var.getContentWidth();
                                }
                                cs6 cs6Var2 = ve8Var.J0;
                                float f = cs6Var2.e;
                                float f2 = cs6Var2.f;
                                float f3 = contentWidth;
                                float f4 = contentHeight;
                                canvas.clipRect(((-contentWidth) * f) / 2.0f, ((-contentHeight) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                                float f5 = ve8Var.J0.c;
                                canvas.scale(f5, f5);
                                cs6 cs6Var3 = ve8Var.J0;
                                canvas.translate(cs6Var3.a * f3, cs6Var3.b * f4);
                                canvas.rotate(ve8Var.J0.d + cs6Var.k);
                                if (ve8Var.J0.l) {
                                    canvas.scale(-1.0f, 1.0f);
                                }
                                canvas.rotate(ve8Var.getOrientation());
                            }
                            canvas.translate((-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f);
                            rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            canvas.drawBitmap(bitmap, rect2, rect, paint);
                        }
                        canvas.restore();
                    }
                    canvas.restore();
                    return;
                }
                return;
            case 24:
                spa spaVar = (spa) obj;
                Drawable drawable = spaVar.j1;
                drawable.setBounds(0, spaVar.l1 - spaVar.r0, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                return;
            case 28:
                p9b p9bVar = (p9b) obj;
                ImageReceiver imageReceiver = p9bVar.z0;
                fsa fsaVar2 = p9bVar.x0;
                if (p9bVar.y0 != null) {
                    canvas.save();
                    float d3 = p9bVar.w0.d(p9bVar.v0);
                    canvas.scale(1.0f - (d3 * 2.0f), 1.0f, fsaVar2.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, ig4.z(1.0f, d3, 4.0f * d3, 0.25f));
                    imageReceiver.i0(0.0f, 0.0f, (int) fsaVar2.a, (int) fsaVar2.b);
                    imageReceiver.h(canvas, null);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(of6.G(((vc8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            case 8:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
            case 9:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(of6.G(((je8) obj).b.size(), "AccDescrSendPhotos", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                if (((PopupNotificationActivity) obj).c() || ((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return true;
                }
                return false;
            case 24:
                spa spaVar = (spa) obj;
                if (motionEvent.getAction() == 0 && spaVar.l1 != 0 && motionEvent.getY() < spaVar.l1) {
                    spaVar.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        usa[] usaVarArr;
        FrameLayout frameLayout;
        float f;
        boolean z2;
        int i5;
        float M;
        int i6;
        Activity activity;
        byte b = this.a;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                rl6 rl6Var = (rl6) obj;
                for (usa usaVar : rl6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) usaVar.getLayoutParams();
                    int M2 = ol.M(16.0f) + getHeight();
                    if (!usaVar.a() && rl6Var.c.getVisibility() == 0) {
                        M2 += ol.M(230.0f);
                    }
                    usaVar.layout(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, getWidth() - marginLayoutParams.rightMargin, M2);
                }
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                en6 en6Var = (en6) obj;
                en6Var.l0();
                en6Var.j0();
                en6Var.f0();
                return;
            case 18:
                super.onLayout(z, i, i2, i3, i4);
                vz9 vz9Var = (vz9) obj;
                z56 z56Var = vz9Var.s;
                osa osaVar = vz9Var.w;
                Drawable drawable = vz9Var.F;
                if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    if (vz9Var.y != null) {
                        float f2 = vz9Var.I;
                        float f3 = bounds.left + f2;
                        float f4 = bounds.right + f2;
                        float f5 = vz9Var.J;
                        float f6 = bounds.top + f5;
                        float f7 = bounds.bottom + f5;
                        if (!vz9Var.M) {
                            int i7 = ((f4 - frameLayout.getMeasuredWidth()) > ol.M(8.0f) ? 1 : ((f4 - frameLayout.getMeasuredWidth()) == ol.M(8.0f) ? 0 : -1));
                            ViewGroup viewGroup = vz9Var.E;
                            if (i7 < 0) {
                                viewGroup.setPivotX(ol.M(6.0f));
                                vz9Var.y.setX(Math.min(osaVar.getWidth() - vz9Var.y.getWidth(), f3 - ol.M(10.0f)) - osaVar.getX());
                                z2 = false;
                                f = 16.0f;
                            } else {
                                viewGroup.setPivotX(viewGroup.getMeasuredWidth() - ol.M(6.0f));
                                f = 16.0f;
                                vz9Var.y.setX(Math.max(ol.M(8.0f), (ol.M(4.0f) + f4) - vz9Var.y.getMeasuredWidth()) - osaVar.getX());
                                z2 = true;
                            }
                            float x = vz9Var.y.getX();
                            if (z2) {
                                M = ((x + vz9Var.y.getWidth()) - ol.M(6.0f)) - f4;
                            } else {
                                M = (x + ol.M(10.0f)) - f3;
                            }
                            vz9Var.H = M;
                        } else {
                            f = 16.0f;
                            z2 = false;
                        }
                        if (vz9Var.G != null) {
                            i5 = ol.M(21.0f);
                        } else {
                            i5 = 0;
                        }
                        float f8 = f7 + i5;
                        int i8 = ((vz9Var.y.getMeasuredHeight() + f8) > (z56Var.getMeasuredHeight() - ol.M(f)) ? 1 : ((vz9Var.y.getMeasuredHeight() + f8) == (z56Var.getMeasuredHeight() - ol.M(f)) ? 0 : -1));
                        ViewGroup viewGroup2 = vz9Var.E;
                        if (i8 > 0) {
                            viewGroup2.setPivotY(viewGroup2.getMeasuredHeight() - ol.M(6.0f));
                            vz9Var.y.setY(((f6 - ol.M(4.0f)) - vz9Var.y.getMeasuredHeight()) - osaVar.getY());
                            z3 = true;
                        } else {
                            viewGroup2.setPivotY(ol.M(6.0f));
                            vz9Var.y.setY(Math.min((z56Var.getHeight() - vz9Var.y.getMeasuredHeight()) - ol.M(f), f8) - osaVar.getY());
                        }
                        by5 by5Var = vz9Var.x;
                        by5Var.M = true;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = by5Var.I;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.c = z2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = z3;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    i6 = windowInsets.getSystemWindowInsetLeft();
                } else {
                    i6 = 0;
                }
                eu euVar = secretMediaViewer.e;
                euVar.layout(i6, 0, euVar.getMeasuredWidth() + i6, secretMediaViewer.e.getMeasuredHeight());
                if (z) {
                    if (secretMediaViewer.J0 == null) {
                        secretMediaViewer.x0 = 1.0f;
                        secretMediaViewer.v0 = 0.0f;
                        secretMediaViewer.w0 = 0.0f;
                    }
                    secretMediaViewer.o(secretMediaViewer.x0);
                    return;
                }
                return;
            case 20:
                super.onLayout(z, i, i2, i3, i4);
                ((u3a) obj).d();
                return;
            case 21:
                super.onLayout(z, i, i2, i3, i4);
                m5a m5aVar = (m5a) obj;
                Context context = m5aVar.getContext();
                while (true) {
                    if (context instanceof ContextWrapper) {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        activity = null;
                    }
                }
                if (activity != null) {
                    View decorView = activity.getWindow().getDecorView();
                    Bitmap bitmap = m5aVar.n;
                    if (bitmap == null || bitmap.getWidth() != decorView.getMeasuredWidth() || m5aVar.n.getHeight() != decorView.getMeasuredHeight()) {
                        m5aVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((spa) obj).z0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        usa[] usaVarArr;
        int x0;
        float f;
        float top;
        int measuredHeight;
        vb vbVar;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onMeasure(i, i2);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight2 = getMeasuredHeight();
                rl6 rl6Var = (rl6) obj;
                for (usa usaVar : rl6Var.b) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) usaVar.getLayoutParams();
                    int M = ol.M(16.0f) + (measuredHeight2 - marginLayoutParams.topMargin);
                    if (!usaVar.a() && rl6Var.c.getVisibility() == 0) {
                        M += ol.M(230.0f);
                    }
                    usaVar.measure(View.MeasureSpec.makeMeasureSpec((measuredWidth - marginLayoutParams.rightMargin) - marginLayoutParams.leftMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
                }
                return;
            case 5:
                wq7 wq7Var = (wq7) obj;
                int x02 = wq7Var.x0();
                int i4 = 0;
                while (true) {
                    tq7[] tq7VarArr = wq7Var.b;
                    if (i4 < tq7VarArr.length) {
                        tq7 tq7Var = tq7VarArr[i4];
                        if (i4 == 2) {
                            x0 = wq7Var.A0();
                        } else {
                            x0 = wq7Var.x0() - ol.M(9.0f);
                        }
                        int M2 = ol.M(48.0f) + x0;
                        sq7 sq7Var = tq7Var.g;
                        if (sq7Var != null && sq7Var.getPaddingTop() != M2) {
                            sq7 sq7Var2 = tq7Var.g;
                            sq7Var2.setPadding(0, M2, 0, sq7Var2.getPaddingBottom());
                        }
                        lq7 lq7Var = tq7Var.i;
                        if (lq7Var != null) {
                            lq7Var.setIndicatorTop(M2);
                        }
                        i4++;
                    } else {
                        wq7Var.x1();
                        mq7 mq7Var = wq7Var.L;
                        if (mq7Var != null && mq7Var.getLayoutParams().height != ol.M(8.0f) + x02) {
                            wq7Var.L.getLayoutParams().height = ol.M(8.0f) + x02;
                            wq7Var.L.requestLayout();
                        }
                        super.onMeasure(i, i2);
                        return;
                    }
                }
                break;
            case 6:
                g98 g98Var = (g98) obj;
                FrameLayout frameLayout = g98Var.M;
                if (frameLayout != null) {
                    ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).height = a.getCurrentActionBarHeight();
                    ((ViewGroup.MarginLayoutParams) g98Var.M.getLayoutParams()).topMargin = ol.m;
                }
                super.onMeasure(i, i2);
                return;
            case 13:
                cq8 cq8Var = (cq8) obj;
                if (cq8Var.I0) {
                    cq8Var.p1 = View.MeasureSpec.getSize(i);
                } else {
                    cq8Var.p1 = (int) (Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) * 0.8f);
                }
                super.onMeasure(i, i2);
                return;
            case 14:
                super.onMeasure(i, i2);
                pq8 pq8Var = (pq8) ((ly0) obj).d;
                ib4 ib4Var = pq8Var.i2;
                if (ib4Var != null) {
                    top = ib4Var.getTop();
                    measuredHeight = pq8Var.i2.getMeasuredHeight();
                } else {
                    View view = pq8Var.s2;
                    if (view != null) {
                        top = view.getTop();
                        measuredHeight = pq8Var.s2.getMeasuredHeight();
                    } else {
                        f = 0.0f;
                        pq8Var.h2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
                        return;
                    }
                }
                f = (measuredHeight / 2.0f) + top;
                pq8Var.h2.setTranslationY(f - (vbVar.getMeasuredHeight() / 2.0f));
                return;
            case 16:
                super.onMeasure(i, i2);
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).R3();
                return;
            case 19:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                WindowInsets windowInsets = secretMediaViewer.f0;
                if (windowInsets != null) {
                    if (ol.y) {
                        int i5 = ol.q.y;
                        if (size2 > i5) {
                            size2 = i5;
                        }
                        size2 += ol.m;
                    }
                    size2 -= windowInsets.getSystemWindowInsetBottom();
                    size -= windowInsets.getSystemWindowInsetRight();
                } else {
                    int i6 = ol.q.y;
                    if (size2 > i6) {
                        size2 = i6;
                    }
                }
                setMeasuredDimension(size, size2);
                WindowInsets windowInsets2 = secretMediaViewer.f0;
                if (windowInsets2 != null) {
                    size -= windowInsets2.getSystemWindowInsetLeft();
                }
                secretMediaViewer.e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                return;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 24:
                spa spaVar = (spa) obj;
                r1a r1aVar = spaVar.h1;
                int size3 = View.MeasureSpec.getSize(i2) - ol.m;
                getMeasuredWidth();
                int y = cn9.y(54.0f, ih6.g(), cn9.w(56.0f, ol.M(56.0f), 1));
                int i7 = size3 / 5;
                if (y < i7 * 3) {
                    i3 = ol.M(8.0f);
                } else {
                    i3 = i7 << 1;
                    if (y < size3) {
                        i3 -= size3 - y;
                    }
                }
                if (r1aVar.getPaddingTop() != i3) {
                    spaVar.m1 = true;
                    r1aVar.setPadding(0, i3, 0, ol.M(8.0f));
                    spaVar.m1 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(y, size3), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 18:
                super.onSizeChanged(i, i2, i3, i4);
                vz9 vz9Var = (vz9) this.b;
                rl0.d(vz9Var.h, vz9Var.s);
                ViewGroup viewGroup = vz9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                if (!((PopupNotificationActivity) obj).c() && !((PopupNotificationActivity) getContext()).j(motionEvent)) {
                    return false;
                }
                return true;
            case 15:
                ((jqc) obj).U.onTouchEvent(motionEvent);
                return super.onTouchEvent(motionEvent);
            case 24:
                if (((spa) obj).I || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        switch (this.a) {
            case 12:
                ((PopupNotificationActivity) getContext()).j(null);
                super.requestDisallowInterceptTouchEvent(z);
                return;
            default:
                super.requestDisallowInterceptTouchEvent(z);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                lc9 lc9Var = (lc9) obj;
                super.requestLayout();
                try {
                    measure(View.MeasureSpec.makeMeasureSpec(lc9Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(lc9Var.getMeasuredHeight(), 1073741824));
                    layout(0, 0, lc9Var.c1.getMeasuredWidth(), lc9Var.c1.getMeasuredHeight());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                if (!((spa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 29:
                if (!((mab) obj).W1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setScaleX(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                super.setScaleX(f);
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).R3();
                return;
            case 23:
                super.setScaleX(f);
                ((fha) obj).p0();
                return;
            default:
                super.setScaleX(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                super.setTranslationY(f);
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).H0();
                return;
            case 26:
                super.setTranslationY(f);
                aza azaVar = ((p0b) obj).V1;
                if (azaVar != null && azaVar.getVisibility() == 0) {
                    azaVar.invalidate();
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public z56(p9b p9bVar, Context context) {
        super(context);
        this.a = (byte) 28;
        this.b = p9bVar;
        setWillNotDraw(false);
    }

    public z56(ve8 ve8Var, Context context) {
        super(context);
        this.a = (byte) 10;
        this.b = ve8Var;
        setWillNotDraw(false);
    }

    public z56(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    private final void a(Configuration configuration) {
    }
}
