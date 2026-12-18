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
public final class y82 extends r32 {
    public static final HashMap n0 = new HashMap();
    public f6c M;
    public ev N;
    public ug6 O;
    public x82 P;
    public UndoView Q;
    public TextView R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float a0;
    public v82 b0;
    public boolean c0;
    public ValueAnimator d0;
    public float e0;
    public Drawable f0;
    public ViewPropertyAnimator g0;
    public ChatAttachAlertPhotoLayout h0;
    public boolean i0;
    public int j0;
    public int k0;
    public boolean l0;
    public boolean m0;

    public static int c0(y82 y82Var) {
        return y82Var.getColumnWidth();
    }

    public static float d0(y82 y82Var) {
        return y82Var.getGroupHeightUnit();
    }

    public int getColumnWidth() {
        d42 d42Var = this.d;
        nz nzVar = d42Var.i3;
        int i = nzVar.i - nzVar.h;
        if (i <= 0) {
            i = d42Var.j0 - (d42Var.w << 1);
        }
        return Math.max(1, i);
    }

    public float getGroupHeightUnit() {
        d42 d42Var = this.d;
        return Math.max(1, Math.max(d42Var.j0, d42Var.k0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        xw1 xw1Var = this.d.C0;
        if (xw1Var != null) {
            return xw1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        int i;
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        d42 d42Var = this.d;
        if (d42Var.m()) {
            i = 16;
        } else if (d42Var.o()) {
            i = 6;
        } else {
            i = 12;
        }
        if (currentItemTop < d42Var.N0()) {
            currentItemTop -= cm.M((1.0f - (currentItemTop / d42Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.k0 = Integer.MIN_VALUE;
            this.O.g1(0, 0);
            return;
        }
        if (i <= cm.M(7.0f)) {
            i = -2147483647;
        }
        this.k0 = i;
        requestLayout();
    }

    @Override
    public final void B() {
        p07 p07Var;
        this.b0 = null;
        UndoView undoView = this.Q;
        if (undoView != null) {
            undoView.d(0, false);
        }
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((w82) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                v82 v82Var = (v82) obj2;
                if (v82Var.e && (p07Var = v82Var.b) != null) {
                    p07Var.R = false;
                }
            }
        }
    }

    @Override
    public final void C() {
        this.i0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83.j);
        this.g0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            f0();
        }
        this.P.i(this.h0, true);
    }

    @Override
    public final void I(int i) {
        try {
            this.d.s1.I(i);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        float f;
        int min;
        ev evVar = this.N;
        this.l0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        d42 d42Var = this.d;
        layoutParams.topMargin = d42Var.N0();
        if (d42Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.j0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.j0 = i3;
        }
        int M = i3 - cm.M(52.0f);
        this.j0 = M;
        if (M < 0) {
            this.j0 = 0;
        }
        if (evVar.getPaddingTop() != this.j0 || evVar.getPaddingBottom() != this.f) {
            evVar.x1(evVar.getPaddingLeft(), this.j0, evVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.k0;
        if (i4 != Integer.MIN_VALUE) {
            ug6 ug6Var = this.O;
            if (i4 == -2147483647) {
                min = -this.j0;
            } else {
                min = Math.min(0, (i4 - layoutParams.topMargin) - this.j0);
            }
            ug6Var.g1(0, min);
        }
        TextView textView = this.R;
        if (d42Var.l()) {
            f = 18.0f;
        } else {
            f = 20.0f;
        }
        textView.setTextSize(f);
        this.l0 = false;
    }

    @Override
    public final void O(int i) {
        d42 d42Var = this.d;
        if (i > 1) {
            d42Var.t2.S(0);
        } else {
            d42Var.t2.u(0);
        }
    }

    @Override
    public final void T(r32 r32Var) {
        x82 x82Var = this.P;
        this.i0 = true;
        if (r32Var instanceof ChatAttachAlertPhotoLayout) {
            this.h0 = (ChatAttachAlertPhotoLayout) r32Var;
            x82Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
            x82Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            x82Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            x82Var.c();
            x82Var.requestLayout();
            setAnchor(r32Var.getCurrentItemTop());
            postDelayed(new fq1(this, (byte) 25), 250L);
            x82Var.i(this.h0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83.f);
        this.g0 = interpolator;
        interpolator.start();
        this.d.D(true);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public final boolean X() {
        return true;
    }

    @Override
    public final void b0(jr jrVar) {
        jrVar.a(getWallpaperTop());
    }

    @Override
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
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
        d42 d42Var = this.d;
        if (d42Var.C0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), d42Var.k0 + wallpaperTop);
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
        d42 d42Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A1.setIcon(2131232434);
            d42Var.s1.A1.setText(on6.M0(2131753942, null));
            d42Var.s1.A1.setRightIcon(2131232073);
        }
    }

    public final void g0() {
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((w82) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                v82 v82Var = (v82) obj2;
                RectF b = v82Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                v82Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = v82Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    v82Var.v.recycle();
                }
                v82Var.v = createBitmap;
                v82Var.w = 0.0f;
                v82Var.O.z.invalidate();
            }
        }
    }

    @Override
    public int getCurrentItemTop() {
        ev evVar = this.N;
        if (evVar.getChildCount() <= 0) {
            evVar.setTopGlowOffset(evVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = evVar.getChildAt(0);
        lm9 lm9Var = (lm9) evVar.J(childAt);
        int top = childAt.getTop();
        int M = cm.M(8.0f);
        if (top < cm.M(8.0f) || lm9Var == null || lm9Var.b() != 0) {
            top = M;
        }
        evVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(56.0f) + getListTopPadding();
    }

    @Override
    public y32 getHeaderSpec() {
        CharSequence charSequence;
        y32 headerSpec = super.getHeaderSpec();
        TextView textView = this.R;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        this.d.b0(headerSpec, true);
        return headerSpec;
    }

    @Override
    public RecyclerView getKeyboardList() {
        return this.N;
    }

    @Override
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    public float getPreviewScale() {
        if (!this.d.o()) {
            return 0.8f;
        }
        return 0.45f;
    }

    @Override
    public int getSelectedItemsCount() {
        s82 s82Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.P.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            w82 w82Var = (w82) arrayList2.get(i2);
            if (w82Var != null && (s82Var = w82Var.k) != null && (arrayList = (ArrayList) s82Var.f) != null) {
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
        x82 x82Var = this.P;
        super.onLayout(z, i, i2, i3, i4);
        if (this.k0 != Integer.MIN_VALUE && this.N.getChildCount() > 0) {
            this.k0 = Integer.MIN_VALUE;
        }
        boolean z2 = !this.d.o();
        if (this.m0 != z2) {
            this.m0 = z2;
            int size = x82Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                w82 w82Var = (w82) x82Var.b.get(i5);
                if (((ArrayList) w82Var.k.f).size() == 1) {
                    w82Var.b(w82Var.k, true);
                }
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    @Override
    public final void requestLayout() {
        if (this.l0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        this.d.s1(false);
        return true;
    }
}
