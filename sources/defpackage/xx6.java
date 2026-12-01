package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.mediarouter.app.OverlayListView;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
public final class xx6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final fy6 b;

    public xx6(fy6 fy6Var, boolean z) {
        this.b = fy6Var;
        this.a = z;
    }

    @Override
    public final void onGlobalLayout() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        ImageView.ScaleType scaleType;
        fy6 fy6Var = this.b;
        fy6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (fy6Var.w0) {
            fy6Var.x0 = true;
            return;
        }
        nz6 nz6Var = fy6Var.r;
        int i3 = fy6Var.R.getLayoutParams().height;
        fy6.o(-1, fy6Var.R);
        fy6Var.u(fy6Var.h());
        View decorView = fy6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(fy6Var.getWindow().getAttributes().width, 1073741824), 0);
        fy6.o(i3, fy6Var.R);
        if ((fy6Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) fy6Var.L.getDrawable()).getBitmap()) != null) {
            i = fy6Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = fy6Var.L;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = fy6Var.l(fy6Var.h());
        int size = fy6Var.X.size();
        if (fy6Var.n()) {
            i2 = DesugarCollections.unmodifiableList(nz6Var.v).size() * fy6Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += fy6Var.h0;
        }
        int min = Math.min(i2, fy6Var.g0);
        if (!fy6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (fy6Var.J.getMeasuredHeight() - fy6Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            fy6Var.L.setVisibility(0);
            fy6.o(i, fy6Var.L);
        } else {
            if (fy6Var.R.getMeasuredHeight() + fy6Var.V.getLayoutParams().height >= fy6Var.K.getMeasuredHeight()) {
                fy6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (fy6Var.h() && max <= height) {
            fy6Var.S.setVisibility(0);
        } else {
            fy6Var.S.setVisibility(8);
        }
        if (fy6Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        fy6Var.u(z);
        if (fy6Var.S.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = fy6Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        fy6Var.R.clearAnimation();
        fy6Var.V.clearAnimation();
        fy6Var.K.clearAnimation();
        LinearLayout linearLayout = fy6Var.R;
        boolean z3 = this.a;
        if (z3) {
            fy6Var.f(l2, linearLayout);
            fy6Var.f(min, fy6Var.V);
            fy6Var.f(height, fy6Var.K);
        } else {
            fy6.o(l2, linearLayout);
            fy6.o(min, fy6Var.V);
            fy6.o(height, fy6Var.K);
        }
        fy6.o(rect.height(), fy6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(nz6Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = fy6Var.X;
        if (isEmpty) {
            arrayList.clear();
            fy6Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            fy6Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = fy6Var.V;
                ey6 ey6Var = fy6Var.W;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = ey6Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = fy6Var.s;
                OverlayListView overlayListView2 = fy6Var.V;
                ey6 ey6Var2 = fy6Var.W;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = ey6Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = fy6Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            fy6Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(fy6Var.X);
            hashSet2.removeAll(unmodifiableList);
            fy6Var.Z = hashSet2;
            fy6Var.X.addAll(0, fy6Var.Y);
            fy6Var.X.removeAll(fy6Var.Z);
            fy6Var.W.notifyDataSetChanged();
            if (z3 && fy6Var.v0) {
                if (fy6Var.Z.size() + fy6Var.Y.size() > 0) {
                    fy6Var.V.setEnabled(false);
                    fy6Var.V.requestLayout();
                    fy6Var.w0 = true;
                    fy6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new zx6(fy6Var, hashMap, hashMap2));
                    return;
                }
            }
            fy6Var.Y = null;
            fy6Var.Z = null;
        }
    }
}
