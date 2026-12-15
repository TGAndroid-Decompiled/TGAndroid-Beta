package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class y5f {
    public static void a(v06 v06Var, LinearLayout linearLayout, cyb cybVar, String str, String str2, boolean z, HashSet hashSet, String str3, ku7 ku7Var) {
        int i = gyb.y8;
        c8 c8Var = new c8(0, cybVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(bm.M(16.0f), 0, bm.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = gyb.A6;
        c8Var.d(gyb.u0(i2, cybVar), gyb.u0(i2, cybVar));
        c8Var.setSelectorColor(gyb.p1(0.12f, gyb.u0(i, cybVar)));
        aga agaVar = new aga(str, str3, z, hashSet, c8Var, cybVar);
        agaVar.run();
        if (z) {
            c8Var.setOnClickListener(new wg(str, str3, hashSet, agaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new z93(v06Var, TextUtils.equals(str, str3), ku7Var, str));
        }
        linearLayout.addView(c8Var, l3f.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, ku7 ku7Var, cnc cncVar) {
        boolean z;
        int i;
        boolean z2;
        float f;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        cyb resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        v06 K = v06.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = bm.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = ft8.C(6.0f, view.getHeight() + iArr[1], rect.bottom - bm.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= bm.M(192.0f) + bm.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - bm.M(12.0f), Math.max(bm.M(220.0f) + bm.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - width, bm.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - width, bm.M(8.0f) + (-bm.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = bm.M(1.0f);
            K.d0(-bm.M(16.0f), bm.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-bm.M(2.0f), M, -bm.M(3.0f), M);
            K.Z(gyb.Y(bm.M(10.0f), gyb.u0(gyb.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout i2 = ss9.i(context, 1);
        int u0 = gyb.u0(gyb.y8, resourceProvider);
        gyb.u0(gyb.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232531);
        int p1 = gyb.p1(0.6f, gyb.u0(gyb.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(p1, mode);
        frameLayout.addView(imageView, l3f.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i3 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(ki6.M0(2131745476, null));
        editTextBoldCursor.setHintColor(gyb.u0(gyb.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(gyb.u0(gyb.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(bm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new j(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, l3f.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231992);
        imageView2.setColorFilter(p1, mode);
        imageView2.setBackground(gyb.c0(gyb.p1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(ki6.M0(2131752058, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new k(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, l3f.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        i2.addView(frameLayout, l3f.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(gyb.u0(gyb.X6, resourceProvider));
        i2.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        ol3 ol3Var = new ol3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ol3Var.addView(linearLayout);
        i2.addView(ol3Var, l3f.l(1.0f, -1, 0));
        ww6 ww6Var = new ww6(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, ku7Var, (byte) 5);
        ww6Var.run();
        editTextBoldCursor.addTextChangedListener(new dp2(imageView2, ww6Var, ol3Var));
        K.p = new qi7(editTextBoldCursor, z, cncVar, hashSet);
        int M2 = bm.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i3);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(bm.M(144.0f), Math.min(M2, (rect2.bottom - bm.M(f)) - (bm.M(6.0f) + (bm.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(i2, new LinearLayout.LayoutParams(bm.M(220.0f), M2));
        K.c0();
        i2.getViewTreeObserver().addOnGlobalLayoutListener(new xt7(i2, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, bm.M(216.0f) + bm.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
