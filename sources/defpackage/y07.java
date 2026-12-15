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
        g17Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (g17Var.w0) {
            g17Var.x0 = true;
            return;
        }
        n27 n27Var = g17Var.r;
        int i3 = g17Var.R.getLayoutParams().height;
        g17.o(-1, g17Var.R);
        g17Var.u(g17Var.h());
        View decorView = g17Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(g17Var.getWindow().getAttributes().width, 1073741824), 0);
        g17.o(i3, g17Var.R);
        if ((g17Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) g17Var.L.getDrawable()).getBitmap()) != null) {
            i = g17Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = g17Var.L;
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
        int size = g17Var.X.size();
        if (g17Var.n()) {
            i2 = DesugarCollections.unmodifiableList(n27Var.v).size() * g17Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += g17Var.h0;
        }
        int min = Math.min(i2, g17Var.g0);
        if (!g17Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (g17Var.J.getMeasuredHeight() - g17Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            g17Var.L.setVisibility(0);
            g17.o(i, g17Var.L);
        } else {
            if (g17Var.R.getMeasuredHeight() + g17Var.V.getLayoutParams().height >= g17Var.K.getMeasuredHeight()) {
                g17Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (g17Var.h() && max <= height) {
            g17Var.S.setVisibility(0);
        } else {
            g17Var.S.setVisibility(8);
        }
        if (g17Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        g17Var.u(z);
        if (g17Var.S.getVisibility() == 0) {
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
        g17Var.R.clearAnimation();
        g17Var.V.clearAnimation();
        g17Var.K.clearAnimation();
        LinearLayout linearLayout = g17Var.R;
        boolean z3 = this.a;
        if (z3) {
            g17Var.f(l2, linearLayout);
            g17Var.f(min, g17Var.V);
            g17Var.f(height, g17Var.K);
        } else {
            g17.o(l2, linearLayout);
            g17.o(min, g17Var.V);
            g17.o(height, g17Var.K);
        }
        g17.o(rect.height(), g17Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(n27Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = g17Var.X;
        if (isEmpty) {
            arrayList.clear();
            g17Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            g17Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = g17Var.V;
                f17 f17Var = g17Var.W;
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
                OverlayListView overlayListView2 = g17Var.V;
                f17 f17Var2 = g17Var.W;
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
            ArrayList arrayList2 = g17Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            g17Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(g17Var.X);
            hashSet2.removeAll(unmodifiableList);
            g17Var.Z = hashSet2;
            g17Var.X.addAll(0, g17Var.Y);
            g17Var.X.removeAll(g17Var.Z);
            g17Var.W.notifyDataSetChanged();
            if (z3 && g17Var.v0) {
                if (g17Var.Z.size() + g17Var.Y.size() > 0) {
                    g17Var.V.setEnabled(false);
                    g17Var.V.requestLayout();
                    g17Var.w0 = true;
                    g17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new a17(g17Var, hashMap, hashMap2));
                    return;
                }
            }
            g17Var.Y = null;
            g17Var.Z = null;
        }
    }
}
