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
public final class w77 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final e87 b;

    public w77(e87 e87Var, boolean z) {
        this.b = e87Var;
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
        e87 e87Var = this.b;
        e87Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (e87Var.z0) {
            e87Var.A0 = true;
            return;
        }
        l97 l97Var = e87Var.r;
        int i3 = e87Var.U.getLayoutParams().height;
        e87.o(-1, e87Var.U);
        e87Var.u(e87Var.h());
        View decorView = e87Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(e87Var.getWindow().getAttributes().width, 1073741824), 0);
        e87.o(i3, e87Var.U);
        if ((e87Var.O.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) e87Var.O.getDrawable()).getBitmap()) != null) {
            i = e87Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = e87Var.O;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = e87Var.l(e87Var.h());
        int size = e87Var.a0.size();
        if (e87Var.n()) {
            i2 = DesugarCollections.unmodifiableList(l97Var.v).size() * e87Var.i0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += e87Var.k0;
        }
        int min = Math.min(i2, e87Var.j0);
        if (!e87Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (e87Var.M.getMeasuredHeight() - e87Var.N.getMeasuredHeight());
        if (i > 0 && max <= height) {
            e87Var.O.setVisibility(0);
            e87.o(i, e87Var.O);
        } else {
            if (e87Var.U.getMeasuredHeight() + e87Var.Y.getLayoutParams().height >= e87Var.N.getMeasuredHeight()) {
                e87Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (e87Var.h() && max <= height) {
            e87Var.V.setVisibility(0);
        } else {
            e87Var.V.setVisibility(8);
        }
        if (e87Var.V.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        e87Var.u(z);
        if (e87Var.V.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = e87Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        e87Var.U.clearAnimation();
        e87Var.Y.clearAnimation();
        e87Var.N.clearAnimation();
        LinearLayout linearLayout = e87Var.U;
        boolean z3 = this.a;
        if (z3) {
            e87Var.f(l2, linearLayout);
            e87Var.f(min, e87Var.Y);
            e87Var.f(height, e87Var.N);
        } else {
            e87.o(l2, linearLayout);
            e87.o(min, e87Var.Y);
            e87.o(height, e87Var.N);
        }
        e87.o(rect.height(), e87Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(l97Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = e87Var.a0;
        if (isEmpty) {
            arrayList.clear();
            e87Var.Z.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            e87Var.Z.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = e87Var.Y;
                d87 d87Var = e87Var.Z;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = d87Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = e87Var.s;
                OverlayListView overlayListView2 = e87Var.Y;
                d87 d87Var2 = e87Var.Z;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = d87Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = e87Var.a0;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            e87Var.b0 = hashSet;
            HashSet hashSet2 = new HashSet(e87Var.a0);
            hashSet2.removeAll(unmodifiableList);
            e87Var.c0 = hashSet2;
            e87Var.a0.addAll(0, e87Var.b0);
            e87Var.a0.removeAll(e87Var.c0);
            e87Var.Z.notifyDataSetChanged();
            if (z3 && e87Var.y0) {
                if (e87Var.c0.size() + e87Var.b0.size() > 0) {
                    e87Var.Y.setEnabled(false);
                    e87Var.Y.requestLayout();
                    e87Var.z0 = true;
                    e87Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new y77(e87Var, hashMap, hashMap2));
                    return;
                }
            }
            e87Var.b0 = null;
            e87Var.c0 = null;
        }
    }
}
