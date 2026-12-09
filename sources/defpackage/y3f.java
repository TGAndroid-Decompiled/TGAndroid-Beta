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
public abstract class y3f {
    public static void a(wz5 wz5Var, LinearLayout linearLayout, iwb iwbVar, String str, String str2, boolean z, HashSet hashSet, String str3, tt7 tt7Var) {
        int i = nwb.E8;
        c8 c8Var = new c8(0, iwbVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(bm.M(16.0f), 0, bm.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = nwb.G6;
        c8Var.d(nwb.w0(i2, iwbVar), nwb.w0(i2, iwbVar));
        c8Var.setSelectorColor(nwb.r1(0.12f, nwb.w0(i, iwbVar)));
        xea xeaVar = new xea(str, str3, z, hashSet, c8Var, iwbVar);
        xeaVar.run();
        if (z) {
            c8Var.setOnClickListener(new wg(str, str3, hashSet, xeaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new n93(wz5Var, TextUtils.equals(str, str3), tt7Var, str));
        }
        linearLayout.addView(c8Var, k1f.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, tt7 tt7Var, glc glcVar) {
        boolean z;
        int i;
        boolean z2;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        iwb resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        wz5 K = wz5.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = bm.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = js8.D(6.0f, view.getHeight() + iArr[1], rect.bottom - bm.M(8.0f));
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
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = bm.M(1.0f);
            K.d0(-bm.M(16.0f), bm.M(6.0f) + view.getHeight() + M);
            K.G.set(-bm.M(2.0f), M, -bm.M(3.0f), M);
            K.Z(nwb.b0(bm.M(10.0f), nwb.w0(nwb.d6, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = op9.j(context, 1);
        int w0 = nwb.w0(nwb.E8, resourceProvider);
        nwb.w0(nwb.F8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232531);
        int r1 = nwb.r1(0.6f, nwb.w0(nwb.G6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(r1, mode);
        frameLayout.addView(imageView, k1f.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        boolean z3 = z;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setHintText(kh6.M0(2131745500, null));
        editTextBoldCursor.setHintColor(nwb.w0(nwb.y6, resourceProvider));
        editTextBoldCursor.setCursorColor(nwb.w0(nwb.Di, resourceProvider));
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
        frameLayout.addView(editTextBoldCursor, k1f.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231992);
        imageView2.setColorFilter(r1, mode);
        imageView2.setBackground(nwb.f0(nwb.r1(0.12f, w0), 1, -1));
        imageView2.setContentDescription(kh6.M0(2131752057, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new k(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, k1f.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, k1f.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(nwb.w0(nwb.d7, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        bl3 bl3Var = new bl3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        bl3Var.addView(linearLayout);
        j.addView(bl3Var, k1f.l(1.0f, -1, 0));
        int i2 = i;
        hw6 hw6Var = new hw6(linearLayout, editTextBoldCursor, str, z3, hashSet, K, resourceProvider, tt7Var, (byte) 5);
        hw6Var.run();
        editTextBoldCursor.addTextChangedListener(new ro2(imageView2, hw6Var, bl3Var));
        K.p = new nh7(editTextBoldCursor, z3, glcVar, hashSet, (byte) 4);
        int M2 = bm.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z3) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(bm.M(144.0f), Math.min(M2, (rect2.bottom - bm.M(8.0f)) - (bm.M(6.0f) + (bm.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(bm.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new ht7(j, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, bm.M(216.0f) + bm.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
