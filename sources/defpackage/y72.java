package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
public final class y72 extends t22 {
    public static final HashMap k0 = new HashMap();
    public iwb J;
    public cv K;
    public ra6 L;
    public x72 M;
    public UndoView N;
    public TextView O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public v72 V;
    public boolean W;
    public ValueAnimator a0;
    public float b0;
    public Drawable c0;
    public ViewPropertyAnimator d0;
    public ChatAttachAlertPhotoLayout e0;
    public boolean f0;
    public int g0;
    public int h0;
    public boolean i0;
    public boolean j0;

    public static int c0(y72 y72Var) {
        return y72Var.getColumnWidth();
    }

    public static float d0(y72 y72Var) {
        return y72Var.getGroupHeightUnit();
    }

    public int getColumnWidth() {
        f32 f32Var = this.d;
        jz jzVar = f32Var.f3;
        int i = jzVar.i - jzVar.h;
        if (i <= 0) {
            i = f32Var.g0 - (f32Var.w << 1);
        }
        return Math.max(1, i);
    }

    public float getGroupHeightUnit() {
        f32 f32Var = this.d;
        return Math.max(1, Math.max(f32Var.g0, f32Var.h0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        iw1 iw1Var = this.d.z0;
        if (iw1Var != null) {
            return iw1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        int i;
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        f32 f32Var = this.d;
        if (f32Var.m()) {
            i = 16;
        } else if (f32Var.o()) {
            i = 6;
        } else {
            i = 12;
        }
        if (currentItemTop < f32Var.N0()) {
            currentItemTop -= bm.M((1.0f - (currentItemTop / f32Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.h0 = Integer.MIN_VALUE;
            this.L.g1(0, 0);
            return;
        }
        if (i <= bm.M(7.0f)) {
            i = -2147483647;
        }
        this.h0 = i;
        requestLayout();
    }

    @Override
    public final void B() {
        hu6 hu6Var;
        this.V = null;
        UndoView undoView = this.N;
        if (undoView != null) {
            undoView.d(0, false);
        }
        ArrayList arrayList = this.M.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((w72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                v72 v72Var = (v72) obj2;
                if (v72Var.e && (hu6Var = v72Var.b) != null) {
                    hu6Var.R = false;
                }
            }
        }
    }

    @Override
    public final void C() {
        this.f0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.d0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63.j);
        this.d0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            f0();
        }
        this.M.i(this.e0, true);
    }

    @Override
    public final void J(int i) {
        try {
            this.d.p1.J(i);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        float f;
        int min;
        cv cvVar = this.K;
        this.i0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        f32 f32Var = this.d;
        layoutParams.topMargin = f32Var.N0();
        if (f32Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.g0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.g0 = i3;
        }
        int M = i3 - bm.M(52.0f);
        this.g0 = M;
        if (M < 0) {
            this.g0 = 0;
        }
        if (cvVar.getPaddingTop() != this.g0 || cvVar.getPaddingBottom() != this.f) {
            cvVar.x1(cvVar.getPaddingLeft(), this.g0, cvVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.h0;
        if (i4 != Integer.MIN_VALUE) {
            ra6 ra6Var = this.L;
            if (i4 == -2147483647) {
                min = -this.g0;
            } else {
                min = Math.min(0, (i4 - layoutParams.topMargin) - this.g0);
            }
            ra6Var.g1(0, min);
        }
        TextView textView = this.O;
        if (f32Var.l()) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        textView.setTextSize(f);
        this.i0 = false;
    }

    @Override
    public final void P(int i) {
        f32 f32Var = this.d;
        if (i > 1) {
            f32Var.q2.S(0);
        } else {
            f32Var.q2.u(0);
        }
    }

    @Override
    public final void T(t22 t22Var) {
        x72 x72Var = this.M;
        this.f0 = true;
        if (t22Var instanceof ChatAttachAlertPhotoLayout) {
            this.e0 = (ChatAttachAlertPhotoLayout) t22Var;
            x72Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e0;
            x72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            x72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            x72Var.c();
            x72Var.requestLayout();
            setAnchor(t22Var.getCurrentItemTop());
            postDelayed(new wj1(this, (byte) 28), 250L);
            x72Var.i(this.e0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.d0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63.f);
        this.d0 = interpolator;
        interpolator.start();
        this.d.F(true);
    }

    @Override
    public final void V() {
        this.K.C0(0);
    }

    @Override
    public final boolean X() {
        return true;
    }

    @Override
    public final void b0(hr hrVar) {
        hrVar.a(getWallpaperTop());
    }

    @Override
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e0;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.c(editable);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean e0 = e0(canvas);
        super.dispatchDraw(canvas);
        if (e0) {
            canvas.restore();
        }
    }

    public final boolean e0(Canvas canvas) {
        Drawable wallpaper;
        f32 f32Var = this.d;
        if (f32Var.z0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), f32Var.h0 + wallpaperTop);
        wallpaper.draw(canvas);
        return true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        boolean e0 = e0(canvas);
        super.f(canvas, rectF);
        if (e0) {
            canvas.restore();
        }
    }

    public final void f0() {
        f32 f32Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.r1.setIcon(2131232430);
            f32Var.p1.r1.setText(kh6.M0(2131753942, null));
            f32Var.p1.r1.setRightIcon(2131232069);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.M.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((w72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                v72 v72Var = (v72) obj2;
                RectF b = v72Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                v72Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = v72Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    v72Var.v.recycle();
                }
                v72Var.v = createBitmap;
                v72Var.w = 0.0f;
                v72Var.O.z.invalidate();
            }
        }
    }

    @Override
    public int getCurrentItemTop() {
        cv cvVar = this.K;
        if (cvVar.getChildCount() <= 0) {
            cvVar.setTopGlowOffset(cvVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        re9 re9Var = (re9) cvVar.H(childAt);
        int top = childAt.getTop();
        int M = bm.M(8.0f);
        if (top < bm.M(8.0f) || re9Var == null || re9Var.b() != 0) {
            top = M;
        }
        cvVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override
    public a32 getHeaderSpec() {
        CharSequence charSequence;
        a32 headerSpec = super.getHeaderSpec();
        TextView textView = this.O;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        this.d.c0(headerSpec, true);
        return headerSpec;
    }

    @Override
    public RecyclerView getKeyboardList() {
        return this.K;
    }

    @Override
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    public float getPreviewScale() {
        if (!this.d.o()) {
            return 0.8f;
        }
        return 0.45f;
    }

    @Override
    public int getSelectedItemsCount() {
        s72 s72Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.M.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            w72 w72Var = (w72) arrayList2.get(i2);
            if (w72Var != null && (s72Var = w72Var.k) != null && (arrayList = (ArrayList) s72Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x72 x72Var = this.M;
        super.onLayout(z, i, i2, i3, i4);
        if (this.h0 != Integer.MIN_VALUE && this.K.getChildCount() > 0) {
            this.h0 = Integer.MIN_VALUE;
        }
        boolean z2 = !this.d.o();
        if (this.j0 != z2) {
            this.j0 = z2;
            int size = x72Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                w72 w72Var = (w72) x72Var.b.get(i5);
                if (((ArrayList) w72Var.k.f).size() == 1) {
                    w72Var.b(w72Var.k, true);
                }
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    @Override
    public final boolean r() {
        this.d.s1(false);
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }
}
