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
public final class y07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final g17 b;

    public y07(g17 g17Var, boolean z) {
        this.b = g17Var;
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
        g17 g17Var = this.b;
        g17Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (g17Var.z0) {
            g17Var.A0 = true;
            return;
        }
        o27 o27Var = g17Var.r;
        int i3 = g17Var.U.getLayoutParams().height;
        g17.o(-1, g17Var.U);
        g17Var.u(g17Var.h());
        View decorView = g17Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(g17Var.getWindow().getAttributes().width, 1073741824), 0);
        g17.o(i3, g17Var.U);
        if ((g17Var.O.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) g17Var.O.getDrawable()).getBitmap()) != null) {
            i = g17Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = g17Var.O;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = g17Var.l(g17Var.h());
        int size = g17Var.a0.size();
        if (g17Var.n()) {
            i2 = DesugarCollections.unmodifiableList(o27Var.v).size() * g17Var.i0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += g17Var.k0;
        }
        int min = Math.min(i2, g17Var.j0);
        if (!g17Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (g17Var.M.getMeasuredHeight() - g17Var.N.getMeasuredHeight());
        if (i > 0 && max <= height) {
            g17Var.O.setVisibility(0);
            g17.o(i, g17Var.O);
        } else {
            if (g17Var.U.getMeasuredHeight() + g17Var.Y.getLayoutParams().height >= g17Var.N.getMeasuredHeight()) {
                g17Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (g17Var.h() && max <= height) {
            g17Var.V.setVisibility(0);
        } else {
            g17Var.V.setVisibility(8);
        }
        if (g17Var.V.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        g17Var.u(z);
        if (g17Var.V.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = g17Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        g17Var.U.clearAnimation();
        g17Var.Y.clearAnimation();
        g17Var.N.clearAnimation();
        LinearLayout linearLayout = g17Var.U;
        boolean z3 = this.a;
        if (z3) {
            g17Var.f(l2, linearLayout);
            g17Var.f(min, g17Var.Y);
            g17Var.f(height, g17Var.N);
        } else {
            g17.o(l2, linearLayout);
            g17.o(min, g17Var.Y);
            g17.o(height, g17Var.N);
        }
        g17.o(rect.height(), g17Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(o27Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = g17Var.a0;
        if (isEmpty) {
            arrayList.clear();
            g17Var.Z.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            g17Var.Z.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = g17Var.Y;
                f17 f17Var = g17Var.Z;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = f17Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = g17Var.s;
                OverlayListView overlayListView2 = g17Var.Y;
                f17 f17Var2 = g17Var.Z;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = f17Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = g17Var.a0;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            g17Var.b0 = hashSet;
            HashSet hashSet2 = new HashSet(g17Var.a0);
            hashSet2.removeAll(unmodifiableList);
            g17Var.c0 = hashSet2;
            g17Var.a0.addAll(0, g17Var.b0);
            g17Var.a0.removeAll(g17Var.c0);
            g17Var.Z.notifyDataSetChanged();
            if (z3 && g17Var.y0) {
                if (g17Var.c0.size() + g17Var.b0.size() > 0) {
                    g17Var.Y.setEnabled(false);
                    g17Var.Y.requestLayout();
                    g17Var.z0 = true;
                    g17Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new a17(g17Var, hashMap, hashMap2));
                    return;
                }
            }
            g17Var.b0 = null;
            g17Var.c0 = null;
        }
    }
}
