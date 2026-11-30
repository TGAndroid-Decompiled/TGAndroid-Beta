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
public final class xv6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final boolean a;
    public final fw6 b;

    public xv6(fw6 fw6Var, boolean z) {
        this.b = fw6Var;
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
        fw6 fw6Var = this.b;
        fw6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (fw6Var.w0) {
            fw6Var.x0 = true;
            return;
        }
        nx6 nx6Var = fw6Var.r;
        int i3 = fw6Var.R.getLayoutParams().height;
        fw6.o(-1, fw6Var.R);
        fw6Var.u(fw6Var.h());
        View decorView = fw6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(fw6Var.getWindow().getAttributes().width, 1073741824), 0);
        fw6.o(i3, fw6Var.R);
        if ((fw6Var.L.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) fw6Var.L.getDrawable()).getBitmap()) != null) {
            i = fw6Var.k(bitmap.getWidth(), bitmap.getHeight());
            ImageView imageView = fw6Var.L;
            if (bitmap.getWidth() >= bitmap.getHeight()) {
                scaleType = ImageView.ScaleType.FIT_XY;
            } else {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            imageView.setScaleType(scaleType);
        } else {
            i = 0;
        }
        int l = fw6Var.l(fw6Var.h());
        int size = fw6Var.X.size();
        if (fw6Var.n()) {
            i2 = DesugarCollections.unmodifiableList(nx6Var.v).size() * fw6Var.f0;
        } else {
            i2 = 0;
        }
        if (size > 0) {
            i2 += fw6Var.h0;
        }
        int min = Math.min(i2, fw6Var.g0);
        if (!fw6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (fw6Var.J.getMeasuredHeight() - fw6Var.K.getMeasuredHeight());
        if (i > 0 && max <= height) {
            fw6Var.L.setVisibility(0);
            fw6.o(i, fw6Var.L);
        } else {
            if (fw6Var.R.getMeasuredHeight() + fw6Var.V.getLayoutParams().height >= fw6Var.K.getMeasuredHeight()) {
                fw6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        }
        if (fw6Var.h() && max <= height) {
            fw6Var.S.setVisibility(0);
        } else {
            fw6Var.S.setVisibility(8);
        }
        if (fw6Var.S.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        fw6Var.u(z);
        if (fw6Var.S.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int l2 = fw6Var.l(z2);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        fw6Var.R.clearAnimation();
        fw6Var.V.clearAnimation();
        fw6Var.K.clearAnimation();
        LinearLayout linearLayout = fw6Var.R;
        boolean z3 = this.a;
        if (z3) {
            fw6Var.f(l2, linearLayout);
            fw6Var.f(min, fw6Var.V);
            fw6Var.f(height, fw6Var.K);
        } else {
            fw6.o(l2, linearLayout);
            fw6.o(min, fw6Var.V);
            fw6.o(height, fw6Var.K);
        }
        fw6.o(rect.height(), fw6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(nx6Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = fw6Var.X;
        if (isEmpty) {
            arrayList.clear();
            fw6Var.W.notifyDataSetChanged();
        } else if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            fw6Var.W.notifyDataSetChanged();
        } else {
            if (z3) {
                OverlayListView overlayListView = fw6Var.V;
                ew6 ew6Var = fw6Var.W;
                hashMap = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i4 = 0; i4 < overlayListView.getChildCount(); i4++) {
                    Object item = ew6Var.getItem(firstVisiblePosition + i4);
                    View childAt = overlayListView.getChildAt(i4);
                    hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                hashMap = null;
            }
            if (z3) {
                Context context = fw6Var.s;
                OverlayListView overlayListView2 = fw6Var.V;
                ew6 ew6Var2 = fw6Var.W;
                hashMap2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i5 = 0; i5 < overlayListView2.getChildCount(); i5++) {
                    Object item2 = ew6Var2.getItem(firstVisiblePosition2 + i5);
                    View childAt2 = overlayListView2.getChildAt(i5);
                    Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(createBitmap));
                    hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
                }
            } else {
                hashMap2 = null;
            }
            ArrayList arrayList2 = fw6Var.X;
            HashSet hashSet = new HashSet(unmodifiableList);
            hashSet.removeAll(arrayList2);
            fw6Var.Y = hashSet;
            HashSet hashSet2 = new HashSet(fw6Var.X);
            hashSet2.removeAll(unmodifiableList);
            fw6Var.Z = hashSet2;
            fw6Var.X.addAll(0, fw6Var.Y);
            fw6Var.X.removeAll(fw6Var.Z);
            fw6Var.W.notifyDataSetChanged();
            if (z3 && fw6Var.v0) {
                if (fw6Var.Z.size() + fw6Var.Y.size() > 0) {
                    fw6Var.V.setEnabled(false);
                    fw6Var.V.requestLayout();
                    fw6Var.w0 = true;
                    fw6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new zv6(fw6Var, hashMap, hashMap2));
                    return;
                }
            }
            fw6Var.Y = null;
            fw6Var.Z = null;
        }
    }
}
