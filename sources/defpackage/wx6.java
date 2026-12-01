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
public final class wx6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final ey6 b;

    public wx6(ey6 ey6Var, boolean z) {
        this.b = ey6Var;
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
        ey6 ey6Var = this.b;
        ey6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (ey6Var.w0) {
            ey6Var.x0 = true;
            return;
        }
        mz6 mz6Var = ey6Var.r;
        int i3 = ey6Var.R.getLayoutParams().height;
        ey6.o(-1, ey6Var.R);
        ey6Var.u(ey6Var.h());
        View decorView = ey6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(ey6Var.getWindow().getAttributes().width, 1073741824), 0);
        ey6.o(i3, ey6Var.R);
        if ((ey6Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) ey6Var.L.getDrawable()).getBitmap()) != null) {
            i = ey6Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = ey6Var.L;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = ey6Var.l(ey6Var.h());
        int size = ey6Var.X.size();
        if (ey6Var.n()) {
            i2 = DesugarCollections.unmodifiableList(mz6Var.v).size() * ey6Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += ey6Var.h0;
        }
        int min = Math.min(i2, ey6Var.g0);
        if (!ey6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (ey6Var.J.getMeasuredHeight() - ey6Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            ey6Var.L.setVisibility(0);
            ey6.o(i, ey6Var.L);
        } else {
            if (ey6Var.R.getMeasuredHeight() + ey6Var.V.getLayoutParams().height >= ey6Var.K.getMeasuredHeight()) {
                ey6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (ey6Var.h() && max <= height) {
            ey6Var.S.setVisibility(0);
        } else {
            ey6Var.S.setVisibility(8);
        }
        if (ey6Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        ey6Var.u(z);
        if (ey6Var.S.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = ey6Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        ey6Var.R.clearAnimation();
        ey6Var.V.clearAnimation();
        ey6Var.K.clearAnimation();
        LinearLayout linearLayout = ey6Var.R;
        boolean z3 = this.a;
        if (z3) {
            ey6Var.f(l2, linearLayout);
            ey6Var.f(min, ey6Var.V);
            ey6Var.f(height, ey6Var.K);
        } else {
            ey6.o(l2, linearLayout);
            ey6.o(min, ey6Var.V);
            ey6.o(height, ey6Var.K);
        }
        ey6.o(rect.height(), ey6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(mz6Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = ey6Var.X;
        if (isEmpty) {
            arrayList.clear();
            ey6Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            ey6Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = ey6Var.V;
                dy6 dy6Var = ey6Var.W;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = dy6Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = ey6Var.s;
                OverlayListView overlayListView2 = ey6Var.V;
                dy6 dy6Var2 = ey6Var.W;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = dy6Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = ey6Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            ey6Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(ey6Var.X);
            hashSet2.removeAll(unmodifiableList);
            ey6Var.Z = hashSet2;
            ey6Var.X.addAll(0, ey6Var.Y);
            ey6Var.X.removeAll(ey6Var.Z);
            ey6Var.W.notifyDataSetChanged();
            if (z3 && ey6Var.v0) {
                if (ey6Var.Z.size() + ey6Var.Y.size() > 0) {
                    ey6Var.V.setEnabled(false);
                    ey6Var.V.requestLayout();
                    ey6Var.w0 = true;
                    ey6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new yx6(ey6Var, hashMap, hashMap2));
                    return;
                }
            }
            ey6Var.Y = null;
            ey6Var.Z = null;
        }
    }
}
