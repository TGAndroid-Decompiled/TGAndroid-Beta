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
public abstract class z2f {
    public static void a(ny5 ny5Var, LinearLayout linearLayout, hvb hvbVar, String str, String str2, boolean z, HashSet hashSet, String str3, hs7 hs7Var) {
        int i = lvb.E8;
        b8 b8Var = new b8(0, hvbVar, linearLayout.getContext(), false, false);
        b8Var.setPadding(pl.M(16.0f), 0, pl.M(15.0f), 0);
        b8Var.setText(str2);
        b8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = lvb.G6;
        b8Var.d(lvb.v0(i2, hvbVar), lvb.v0(i2, hvbVar));
        b8Var.setSelectorColor(lvb.p1(0.12f, lvb.v0(i, hvbVar)));
        rda rdaVar = new rda(str, str3, z, hashSet, b8Var, hvbVar);
        rdaVar.run();
        if (z) {
            b8Var.setOnClickListener(new kg(str, str3, hashSet, rdaVar, (byte) 13));
        } else {
            b8Var.setOnClickListener(new d93(ny5Var, TextUtils.equals(str, str3), hs7Var, str));
        }
        linearLayout.addView(b8Var, j0f.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, hs7 hs7Var, fkc fkcVar) {
        boolean z;
        int i;
        boolean z2;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        hvb resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        ny5 K = ny5.K(eVar, view);
        K.u = false;
        K.v = true;
        K.B = pl.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = xq8.B(6.0f, view.getHeight() + iArr[1], rect.bottom - pl.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= pl.M(192.0f) + pl.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - pl.M(12.0f), Math.max(pl.M(220.0f) + pl.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.m0 = true;
                K.d0(min - width, pl.M(6.0f) + view.getHeight());
            } else {
                K.k0 = true;
                K.d0(min - width, pl.M(8.0f) + (-pl.M(6.0f)));
            }
        } else {
            K.m0 = true;
            K.i = (byte) 3;
            int M = pl.M(1.0f);
            K.d0(-pl.M(16.0f), pl.M(6.0f) + view.getHeight() + M);
            K.F.set(-pl.M(2.0f), M, -pl.M(3.0f), M);
            K.Z(lvb.b0(pl.M(10.0f), lvb.v0(lvb.d6, resourceProvider)));
        }
        K.t = !z;
        K.p0 = true;
        K.s = (short) 51;
        LinearLayout i2 = io9.i(context, 1);
        int v0 = lvb.v0(lvb.E8, resourceProvider);
        lvb.v0(lvb.F8, resourceProvider);
        K.h0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232529);
        int p1 = lvb.p1(0.6f, lvb.v0(lvb.G6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(p1, mode);
        frameLayout.addView(imageView, j0f.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        boolean z3 = z;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setHintText(ag6.M0(2131745508, null));
        editTextBoldCursor.setHintColor(lvb.v0(lvb.y6, resourceProvider));
        editTextBoldCursor.setCursorColor(lvb.v0(lvb.Fi, resourceProvider));
        editTextBoldCursor.setCursorSize(pl.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new j(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, j0f.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231990);
        imageView2.setColorFilter(p1, mode);
        imageView2.setBackground(lvb.f0(lvb.p1(0.12f, v0), 1, -1));
        imageView2.setContentDescription(ag6.M0(2131752056, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new k(editTextBoldCursor, (byte) 1));
        frameLayout.addView(imageView2, j0f.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        i2.addView(frameLayout, j0f.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(lvb.v0(lvb.d7, resourceProvider));
        i2.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        rk3 rk3Var = new rk3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        rk3Var.addView(linearLayout);
        i2.addView(rk3Var, j0f.l(1.0f, -1, 0));
        int i3 = i;
        wu6 wu6Var = new wu6(linearLayout, editTextBoldCursor, str, z3, hashSet, K, resourceProvider, hs7Var, (byte) 5);
        wu6Var.run();
        editTextBoldCursor.addTextChangedListener(new io2(imageView2, wu6Var, rk3Var));
        K.p = new ag7(editTextBoldCursor, z3, fkcVar, hashSet, (byte) 4);
        int M2 = pl.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i3);
        } else if (!z3) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(pl.M(144.0f), Math.min(M2, (rect2.bottom - pl.M(8.0f)) - (pl.M(6.0f) + (pl.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(i2, new LinearLayout.LayoutParams(pl.M(220.0f), M2));
        K.c0();
        i2.getViewTreeObserver().addOnGlobalLayoutListener(new ur7(i2, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, pl.M(216.0f) + pl.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
