package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public class zie extends FrameLayout implements rle {
    public final qza a;
    public final yie b;
    public final yie c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final ule n;

    public zie(int i, ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        boolean z3;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        this.n = uleVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        qza qzaVar = new qza(uleVar, context, true);
        this.a = qzaVar;
        qzaVar.setOnLinkLongPressListener(new nd6(this) {
            public final zie b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zie zieVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zieVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        qzaVar.setTextSize(1, 16.0f);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        qzaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            qzaVar.setLines(1);
            qzaVar.setMaxLines(1);
            qzaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qzaVar.setEllipsize(truncateAt);
        qzaVar.setImportantForAccessibility(2);
        qzaVar.setPadding(nm.M(6.0f), nm.M(2.0f), nm.M(6.0f), nm.M(5.0f));
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        float f2 = i - 6;
        if (z) {
            f = 27.0f;
        } else {
            f = 0.0f;
        }
        addView(qzaVar, euh.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        yie yieVar = new yie(this, context, uleVar, (byte) 0);
        this.b = yieVar;
        yieVar.setOnLinkLongPressListener(new nd6(this) {
            public final zie b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zie zieVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zieVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            yieVar.setLines(1);
            yieVar.setSingleLine(true);
        }
        yieVar.setTextSize(1, 13.0f);
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        yieVar.setGravity(i4);
        yieVar.setImportantForAccessibility(2);
        yieVar.setEllipsize(truncateAt);
        yieVar.setPadding(0, nm.M(1.0f), 0, nm.M(6.0f));
        boolean z4 = fj6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(yieVar, euh.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(yieVar, euh.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        yie yieVar2 = new yie(this, context, uleVar, (byte) 1);
        this.c = yieVar2;
        yieVar2.setOnLinkLongPressListener(new nd6(this) {
            public final zie b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zie zieVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zieVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zieVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zieVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            yieVar2.setLines(1);
            yieVar2.setSingleLine(true);
        }
        yieVar2.setTextSize(1, 13.0f);
        if (fj6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        yieVar2.setGravity(i6);
        yieVar2.setImportantForAccessibility(2);
        yieVar2.setEllipsize(truncateAt);
        yieVar2.setPadding(0, nm.M(1.0f), 0, nm.M(6.0f));
        boolean z5 = fj6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(yieVar2, euh.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(yieVar2, euh.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!fj6.a0 && drawable != null) {
            M = nm.M(58.0f);
        } else {
            M = nm.M(23.0f);
        }
        marginLayoutParams.rightMargin = M;
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        int i = 0;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        imageView.setFocusable(z);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M2 = nm.M(48.0f);
            int i2 = yle.c6;
            ule uleVar = this.n;
            qw9 g0 = yle.g0(M2, 0, yle.u0(i2, uleVar));
            wme M3 = ane.M(i2);
            imageView.setBackground(g0);
            ane.j(imageView, g0, null, M3, uleVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = nm.M(23.0f);
        if (drawable != null) {
            i = nm.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = fj6.a0;
        qza qzaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) qzaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) qzaVar.getLayoutParams()).rightMargin = i3;
        }
        qzaVar.requestLayout();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.a.setText(charSequence);
        this.b.setText(charSequence2);
        this.c.setVisibility(8);
        this.e = z;
        setWillNotDraw(!z);
    }

    public final void d(CharSequence charSequence, String str, String str2) {
        this.a.setText(charSequence);
        this.b.setText(str);
        yie yieVar = this.c;
        yieVar.setVisibility(0);
        yieVar.setText(str2);
        this.e = false;
        setWillNotDraw(true);
    }

    public ImageView getImageView() {
        return this.d;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float M;
        int i;
        if (this.e) {
            ule uleVar = this.n;
            if (uleVar != null) {
                paint = uleVar.c("paintDivider");
            } else {
                paint = yle.h0;
            }
            if (paint == null) {
                paint = yle.h0;
            }
            Paint paint2 = paint;
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence text = this.a.getText();
        CharSequence text2 = this.b.getText();
        if (!TextUtils.isEmpty(text) && !TextUtils.isEmpty(text2)) {
            StringBuilder sb = new StringBuilder();
            if (this.f) {
                charSequence = text2;
            } else {
                charSequence = text;
            }
            sb.append((Object) charSequence);
            sb.append(": ");
            if (!this.f) {
                text = text2;
            }
            sb.append((Object) text);
            accessibilityNodeInfo.setText(sb.toString());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.h) {
            i2 = View.MeasureSpec.makeMeasureSpec(nm.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        yie yieVar = this.b;
        ClickableSpan b = yieVar.b(((int) motionEvent.getX()) - yieVar.getLeft(), ((int) motionEvent.getY()) - yieVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            qza qzaVar = this.a;
            if (qzaVar.a(((int) motionEvent.getX()) - qzaVar.getLeft(), ((int) motionEvent.getY()) - qzaVar.getTop()) != null) {
                z2 = true;
            }
            z = z2;
        }
        if (z) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setContentDescriptionValueFirst(boolean z) {
        this.f = z;
    }

    public void setImage(Drawable drawable) {
        b(drawable, null);
    }

    public void setImageClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.d;
        imageView.setOnClickListener(onClickListener);
        if (onClickListener == null) {
            imageView.setClickable(false);
        }
    }

    @Override
    public final void updateColors() {
        int i = yle.Rc;
        ule uleVar = this.n;
        int a = a(yle.u0(i, uleVar));
        qza qzaVar = this.a;
        qzaVar.setLinkTextColor(a);
        qzaVar.setTextColor(yle.u0(yle.A6, uleVar));
        qzaVar.invalidate();
        int a2 = a(yle.u0(i, uleVar));
        yie yieVar = this.b;
        yieVar.setLinkTextColor(a2);
        int i2 = yle.t6;
        yieVar.setTextColor(yle.u0(i2, uleVar));
        this.c.setTextColor(yle.u0(i2, uleVar));
        yieVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public zie(ule uleVar, Context context, boolean z) {
        this(23, uleVar, context, z, false);
    }
}
