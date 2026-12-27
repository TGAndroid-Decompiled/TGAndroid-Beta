package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
public class vy8 extends FrameLayout implements azb, ag4 {
    public final h22 H;
    public Integer I;
    public final bp0 a;
    public final bp0 b;
    public final krd c;
    public final e10 d;
    public ux8 e;
    public final ImageView f;
    public final ImageView h;
    public i5b n;
    public final wk2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public vy8(Context context, int i, View.OnClickListener onClickListener, krd krdVar) {
        super(context);
        int i2;
        int i3;
        float f;
        int i4;
        float f2;
        int i5;
        int i6;
        int i7;
        float f3;
        float f4;
        int i8;
        int i9;
        float f5;
        float f6;
        int i10;
        int i11;
        float f7;
        float f8;
        int i12;
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 380L, false);
        this.b = new bp0(1, this, d93Var, 380L, false);
        this.c = krdVar;
        e10 e10Var = new e10(this, context, krdVar, (byte) 2);
        this.d = e10Var;
        e10Var.setAllowTextEntitiesIntersection(true);
        qsd.X(e10Var, ord.A6, krdVar);
        qsd.G(e10Var, ord.Rc, krdVar);
        qsd.D(e10Var, ord.B6, krdVar);
        e10Var.setTextSize(1, 16.0f);
        e10Var.setMaxLines(Integer.MAX_VALUE);
        e10Var.setBackground(null);
        e10Var.setImeOptions(e10Var.getImeOptions() | 268435456);
        e10Var.setInputType(e10Var.getInputType() | 16384);
        e10Var.setPadding(an.M(4.0f), an.M(10.0f), an.M(4.0f), an.M(11.0f));
        if (onClickListener != null) {
            if (i == 1) {
                i6 = 92;
            } else {
                i6 = 58;
            }
            boolean z = qo6.a0;
            if (z) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i13 = i7 | 16;
            if (z) {
                f3 = i6;
            } else {
                f3 = 54.0f;
            }
            if (!z) {
                f4 = i6;
            } else {
                f4 = 54.0f;
            }
            addView(e10Var, tzg.d(-1, -2.0f, i13, f3, 0.0f, f4, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(2131231862);
            int i14 = ord.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.s(imageView, i14, krdVar, mode);
            if (qo6.a0) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            addView(imageView, tzg.d(48, 48.0f, i8 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i15 = ord.Ei;
            e4a d0 = ord.d0(ord.u0(i15, krdVar), 1, -1);
            msd M = qsd.M(i15);
            imageView2.setBackground(d0);
            qsd.j(imageView2, d0, null, M, krdVar);
            imageView2.setImageResource(2131232592);
            imageView2.setOnClickListener(onClickListener);
            qsd.s(imageView2, i14, krdVar, mode);
            imageView2.setContentDescription(qo6.M0(2131751521, null));
            boolean z2 = qo6.a0;
            if (z2) {
                i9 = 3;
            } else {
                i9 = 5;
            }
            int i16 = i9 | 48;
            if (z2) {
                f5 = 3.0f;
            } else {
                f5 = 0.0f;
            }
            if (z2) {
                f6 = 0.0f;
            } else {
                f6 = 3.0f;
            }
            addView(imageView2, tzg.d(48, 50.0f, i16, f5, 0.0f, f6, 0.0f));
            i5b i5bVar = new i5b(context);
            this.n = i5bVar;
            i5bVar.setTextSize(13);
            i5b i5bVar2 = this.n;
            if (qo6.a0) {
                i10 = 3;
            } else {
                i10 = 5;
            }
            i5bVar2.setGravity(i10 | 48);
            View view = this.n;
            boolean z3 = qo6.a0;
            if (z3) {
                i11 = 3;
            } else {
                i11 = 5;
            }
            int i17 = i11 | 48;
            if (z3) {
                f7 = 20.0f;
            } else {
                f7 = 0.0f;
            }
            if (z3) {
                f8 = 0.0f;
            } else {
                f8 = 20.0f;
            }
            addView(view, tzg.d(48, 24.0f, i17, f7, 43.0f, f8, 0.0f));
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.r = wk2Var;
            wk2Var.b(-1, i14, ord.e7);
            wk2Var.setContentDescription(qo6.M0(2131754791, null));
            wk2Var.setDrawUnchecked(true);
            wk2Var.a(true, false);
            wk2Var.setAlpha(0.0f);
            wk2Var.setDrawBackgroundAsArc(8);
            if (qo6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            addView(wk2Var, tzg.d(48, 48.0f, i12 | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            wk2Var.setOnClickListener(new View.OnClickListener(this) {
                public final vy8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    vy8 vy8Var = this.b;
                    switch (b) {
                        case 0:
                            wk2 wk2Var2 = vy8Var.r;
                            if (wk2Var2.getTag() != null) {
                                vy8Var.i(vy8Var, !wk2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            vy8Var.k(vy8Var);
                            return;
                    }
                }
            });
        } else {
            if (i == 1) {
                i2 = 70;
            } else {
                i2 = 19;
            }
            boolean z4 = qo6.a0;
            if (z4) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i18 = i3 | 16;
            if (z4) {
                f = i2;
            } else {
                f = 19.0f;
            }
            addView(e10Var, tzg.d(-1, -2.0f, i18, f, 0.0f, z4 ? 19.0f : i2, 0.0f));
        }
        if (i == 1) {
            h22 h22Var = new h22(context);
            this.H = h22Var;
            qsd.s(h22Var, ord.g6, krdVar, PorterDuff.Mode.SRC_IN);
            h22Var.j(f22.e, false);
            int M2 = an.M(9.5f);
            h22Var.setPadding(M2, M2, M2, M2);
            h22Var.setVisibility(8);
            if (this.f == null) {
                i4 = 3;
            } else {
                i4 = 38;
            }
            boolean z5 = qo6.a0;
            if (z5) {
                f2 = i4;
                i5 = 3;
            } else {
                f2 = 0.0f;
                i5 = 5;
            }
            addView(h22Var, tzg.d(48, 48.0f, i5, f2, 0.0f, z5 ? 0.0f : i4, 0.0f));
            int i19 = ord.Ei;
            e4a d02 = ord.d0(ord.u0(i19, krdVar), 1, -1);
            msd M3 = qsd.M(i19);
            h22Var.setBackground(d02);
            qsd.j(h22Var, d02, null, M3, krdVar);
            h22Var.setOnClickListener(new View.OnClickListener(this) {
                public final vy8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    vy8 vy8Var = this.b;
                    switch (b) {
                        case 0:
                            wk2 wk2Var2 = vy8Var.r;
                            if (wk2Var2.getTag() != null) {
                                vy8Var.i(vy8Var, !wk2Var2.a.q);
                                return;
                            }
                            return;
                        default:
                            vy8Var.k(vy8Var);
                            return;
                    }
                }
            });
            h22Var.setContentDescription(qo6.M0(2131751119, null));
        }
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        h22 h22Var;
        int i2;
        if (i == 0) {
            wk2 wk2Var = this.r;
            if (wk2Var != null) {
                CheckBoxBase checkBoxBase = wk2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                wk2Var.invalidate();
            }
        } else if (i == 1 && (h22Var = this.H) != null) {
            float f4 = this.b.e;
            float f5 = 0.85f * f4;
            h22Var.setScaleX(f5);
            h22Var.setScaleY(f5);
            h22Var.setAlpha(f4);
            if (f4 > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            h22Var.setVisibility(i2);
            i5b i5bVar = this.n;
            if (i5bVar != null && this.f == null && i5bVar.getVisibility() == 0) {
                ux8 ux8Var = this.e;
                i5b i5bVar2 = this.n;
                if (ux8Var != null) {
                    i5bVar2.setTranslationY(an.M(36.0f));
                } else {
                    i5bVar2.setTranslationY(an.M(26.0f) * f4);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final ux8 b() {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        int i4;
        float f4;
        float f5;
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ux8 ux8Var = new ux8(getContext(), 38);
        this.e = ux8Var;
        ux8Var.setFocusable(false);
        ux8 ux8Var2 = this.e;
        int i5 = ord.Ei;
        krd krdVar = this.c;
        qsd.R(ux8Var2, ord.d0(ord.u0(i5, krdVar), 1, -1), null, qsd.M(i5), krdVar);
        m6h.a(this.e);
        ux8 ux8Var3 = this.e;
        boolean z = qo6.a0;
        int i6 = 5;
        if (z) {
            i = 3;
        } else {
            i = 5;
        }
        int i7 = i | 48;
        if (z) {
            f = 4.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 4.0f;
        }
        addView(ux8Var3, tzg.d(48, 50.0f, i7, f, 0.0f, f2, 0.0f));
        h22 h22Var = this.H;
        if (h22Var != null) {
            boolean z2 = qo6.a0;
            if (z2) {
                i4 = 3;
            } else {
                i4 = 5;
            }
            int i8 = i4 | 48;
            if (z2) {
                f4 = 44.0f;
            } else {
                f4 = 0.0f;
            }
            if (z2) {
                f5 = 0.0f;
            } else {
                f5 = 44.0f;
            }
            h22Var.setLayoutParams(tzg.d(48, 48.0f, i8, f4, 1.0f, f5, 0.0f));
        }
        e10 e10Var = this.d;
        if (e10Var != null) {
            if (qo6.a0) {
                i2 = ((ViewGroup.MarginLayoutParams) e10Var.getLayoutParams()).rightMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) e10Var.getLayoutParams()).leftMargin;
            }
            float f6 = i2 / an.p;
            if (h22Var != null) {
                i3 = 70;
            } else {
                i3 = 19;
            }
            int i9 = i3 + 24;
            boolean z3 = qo6.a0;
            if (!z3) {
                i6 = 3;
            }
            int i10 = i6 | 16;
            if (z3) {
                f3 = i9;
            } else {
                f3 = f6;
            }
            if (!z3) {
                f6 = i9;
            }
            e10Var.setLayoutParams(tzg.d(-1, -2.0f, i10, f3, 0.0f, f6, 0.0f));
        }
        return this.e;
    }

    @Override
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        int i;
        float f;
        float f2;
        this.y = true;
        i5b i5bVar = new i5b(getContext());
        this.n = i5bVar;
        i5bVar.setTextSize(13);
        i5b i5bVar2 = this.n;
        int i2 = 5;
        if (qo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        i5bVar2.setGravity(i | 48);
        i5b i5bVar3 = this.n;
        boolean z = qo6.a0;
        if (z) {
            i2 = 3;
        }
        int i3 = i2 | 48;
        if (z) {
            f = 20.0f;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 20.0f;
        }
        addView(i5bVar3, tzg.d(48, 24.0f, i3, f, 17.0f, f2, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(vy8 vy8Var) {
        return false;
    }

    public wk2 getCheckBox() {
        return this.r;
    }

    @Override
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override
    public Editable getEditText() {
        return this.d.getText();
    }

    public h22 getEmojiButton() {
        return this.H;
    }

    @Override
    public CharSequence getFieldText() {
        e10 e10Var = this.d;
        if (e10Var.length() > 0) {
            return e10Var.getText();
        }
        return null;
    }

    @Override
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public i5b getTextView2() {
        return this.n;
    }

    public void i(vy8 vy8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        wk2 wk2Var = this.r;
        if (wk2Var.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z == z3) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        if (z) {
            num = 1;
        }
        wk2Var.setTag(num);
        ImageView imageView = this.h;
        float f3 = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.x = animatorSet2;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float[] fArr = {f2};
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wk2Var, property, fArr);
            if (!z) {
                f3 = 1.0f;
            }
            animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(imageView, property, f3));
            this.x.setDuration(180L);
            this.x.start();
            return;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wk2Var.setAlpha(f);
        if (!z) {
            f3 = 1.0f;
        }
        imageView.setAlpha(f3);
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        e10 e10Var = this.d;
        e10Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            e10Var.setSelection(e10Var.length());
        }
        e10Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wk2 wk2Var = this.r;
        if (wk2Var != null) {
            n(p(), false);
            wk2Var.a(g(this), false);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        if (this.w && f()) {
            boolean z = qo6.a0;
            float f2 = 20.0f;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                if (imageView != null) {
                    f = 58.0f;
                } else {
                    f = 20.0f;
                }
                M = an.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                if (imageView != null) {
                    f2 = 58.0f;
                }
                i = an.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        h22 h22Var;
        ImageView imageView;
        e10 e10Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        while (true) {
            int childCount = getChildCount();
            h22Var = this.H;
            imageView = this.f;
            e10Var = this.d;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt != e10Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
                } else if (childAt == h22Var) {
                    h22Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
                    } else {
                        i5b i5bVar = this.n;
                        if (childAt == i5bVar) {
                            i5bVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), 1073741824));
                        } else {
                            wk2 wk2Var = this.r;
                            if (childAt == wk2Var) {
                                wk2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams != null) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
                                } else {
                                    childAt.measure(i, i2);
                                }
                            }
                        }
                    }
                }
            }
            i4++;
        }
        Integer num = this.I;
        if (num != null) {
            i3 = num.intValue();
        } else if (this.n == null) {
            i3 = 42;
        } else if (imageView == null) {
            i3 = 70;
        } else if (h22Var != null) {
            i3 = 144;
        } else {
            i3 = 122;
        }
        e10Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - an.M(i3), 1073741824), 0);
        int measuredHeight = e10Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(an.M(50.0f), e10Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        i5b i5bVar2 = this.n;
        if (i5bVar2 != null && !this.y) {
            if (measuredHeight >= an.M(52.0f)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            i5bVar2.setAlpha(f);
        }
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        krd krdVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            qsd.s(imageView, i, krdVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            qsd.s(imageView2, i, krdVar, PorterDuff.Mode.MULTIPLY);
        }
        h22 h22Var = this.H;
        if (h22Var != null) {
            qsd.s(h22Var, i, krdVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        i5b i5bVar = this.n;
        if (i5bVar == null) {
            return;
        }
        i5bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(vy8 vy8Var) {
    }

    public void l(e10 e10Var) {
    }

    @Override
    public final void e0(float f, int i) {
    }

    public void h(e10 e10Var, ActionMode actionMode) {
    }
}
