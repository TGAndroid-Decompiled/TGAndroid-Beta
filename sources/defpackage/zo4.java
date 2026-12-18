package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class zo4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public zo4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 3 && i != 0 && i != 5 && i != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.n.size();
    }

    @Override
    public final int d(int i) {
        xo4 xo4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (xo4Var = (xo4) arrayList.get(i)) != null) {
            return xo4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.co9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo4.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        vo4 vo4Var;
        int i2;
        int i3;
        int i4;
        int i5;
        Context context = this.d;
        if (i != 0) {
            if (i != 1) {
                int i6 = 5;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                m7c.X(textView, j6c.A6, null);
                                wz8.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (on6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (on6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, zdf.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                m7c.X(textView2, j6c.t6, null);
                                wz8.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (on6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (on6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, zdf.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                ub9 ub9Var = new ub9(context);
                                frameLayout.c = ub9Var;
                                ub9Var.setText(on6.M0(2131754479, null));
                                m7c.X(ub9Var, j6c.Bi, null);
                                ub9Var.setProgressColor(j6c.v0(null, j6c.wi, false));
                                int i7 = j6c.xi;
                                int v0 = j6c.v0(null, i7, false);
                                j6c.v0(null, j6c.zi, false);
                                ub9Var.setBackground(b6c.e(v0, 14.0f));
                                Drawable background = ub9Var.getBackground();
                                i7c M = m7c.M(i7);
                                ub9Var.setBackground(background);
                                m7c.j(ub9Var, background, M, null, null);
                                frameLayout.addView(ub9Var, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new tj3(this, frameLayout, (byte) 13));
                                vo4Var = frameLayout;
                            } else {
                                vo4Var = new f3c(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            t3b t3bVar = new t3b(context);
                            frameLayout2.a = t3bVar;
                            t3bVar.setTextSize(16);
                            if (!on6.a0) {
                                i6 = 3;
                            }
                            t3bVar.setGravity(i6);
                            int i8 = j6c.i6;
                            m7c.W(t3bVar, i8, null);
                            t3bVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(t3bVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            vo4Var = frameLayout2;
                        }
                    } else {
                        vo4Var = new r3c(context);
                    }
                } else {
                    vo4 vo4Var2 = new vo4(this.e, context);
                    vo4Var2.setOnReorderButtonTouchListener(new h8(this, vo4Var2, (byte) 5));
                    vo4Var2.setOnOptionsClick(new kk3(this, (byte) 19));
                    vo4Var = vo4Var2;
                }
            } else {
                SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, 2131751674, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, zdf.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new kk3(frameLayout3, (byte) 18));
                TextView textView3 = new TextView(context);
                m7c.X(textView3, j6c.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(V2);
                frameLayout3.addView(textView3, zdf.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                vo4Var = frameLayout3;
            }
        } else {
            vo4Var = new qq5(context);
        }
        return new co9(vo4Var);
    }
}
