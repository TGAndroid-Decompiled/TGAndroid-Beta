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
public class zqb extends FrameLayout implements otb {
    public final kva a;
    public final yqb b;
    public final yqb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final rtb n;

    public zqb(int i, rtb rtbVar, Context context, boolean z, boolean z2) {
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
        this.n = rtbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        kva kvaVar = new kva(rtbVar, context, true);
        this.a = kvaVar;
        kvaVar.setOnLinkLongPressListener(new la6(this) {
            public final zqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zqb zqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        kvaVar.setTextSize(1, 16.0f);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kvaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            kvaVar.setLines(1);
            kvaVar.setMaxLines(1);
            kvaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        kvaVar.setEllipsize(truncateAt);
        kvaVar.setImportantForAccessibility(2);
        kvaVar.setPadding(ol.M(6.0f), ol.M(2.0f), ol.M(6.0f), ol.M(5.0f));
        if (of6.a0) {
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
        addView(kvaVar, sye.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        yqb yqbVar = new yqb(this, context, rtbVar, (byte) 0);
        this.b = yqbVar;
        yqbVar.setOnLinkLongPressListener(new la6(this) {
            public final zqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zqb zqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            yqbVar.setLines(1);
            yqbVar.setSingleLine(true);
        }
        yqbVar.setTextSize(1, 13.0f);
        if (of6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        yqbVar.setGravity(i4);
        yqbVar.setImportantForAccessibility(2);
        yqbVar.setEllipsize(truncateAt);
        yqbVar.setPadding(0, ol.M(1.0f), 0, ol.M(6.0f));
        boolean z4 = of6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(yqbVar, sye.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(yqbVar, sye.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        yqb yqbVar2 = new yqb(this, context, rtbVar, (byte) 1);
        this.c = yqbVar2;
        yqbVar2.setOnLinkLongPressListener(new la6(this) {
            public final zqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zqb zqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zqbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(ol.M(60.0f));
        } else {
            yqbVar2.setLines(1);
            yqbVar2.setSingleLine(true);
        }
        yqbVar2.setTextSize(1, 13.0f);
        if (of6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        yqbVar2.setGravity(i6);
        yqbVar2.setImportantForAccessibility(2);
        yqbVar2.setEllipsize(truncateAt);
        yqbVar2.setPadding(0, ol.M(1.0f), 0, ol.M(6.0f));
        boolean z5 = of6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(yqbVar2, sye.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(yqbVar2, sye.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!of6.a0 && drawable != null) {
            M = ol.M(58.0f);
        } else {
            M = ol.M(23.0f);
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
            int M2 = ol.M(48.0f);
            int i2 = wtb.i6;
            rtb rtbVar = this.n;
            eg0 h0 = wtb.h0(M2, 0, wtb.v0(i2, rtbVar));
            qub M3 = uub.M(i2);
            imageView.setBackground(h0);
            uub.j(imageView, h0, null, M3, rtbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = ol.M(23.0f);
        if (drawable != null) {
            i = ol.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = of6.a0;
        kva kvaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) kvaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) kvaVar.getLayoutParams()).rightMargin = i3;
        }
        kvaVar.requestLayout();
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
        yqb yqbVar = this.c;
        yqbVar.setVisibility(0);
        yqbVar.setText(str2);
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
            rtb rtbVar = this.n;
            if (rtbVar != null) {
                paint = rtbVar.e("paintDivider");
            } else {
                paint = wtb.j0;
            }
            if (paint == null) {
                paint = wtb.j0;
            }
            Paint paint2 = paint;
            if (of6.a0) {
                M = 0.0f;
            } else {
                M = ol.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (of6.a0) {
                i = ol.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(ol.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        yqb yqbVar = this.b;
        ClickableSpan b = yqbVar.b(((int) motionEvent.getX()) - yqbVar.getLeft(), ((int) motionEvent.getY()) - yqbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kva kvaVar = this.a;
            if (kvaVar.a(((int) motionEvent.getX()) - kvaVar.getLeft(), ((int) motionEvent.getY()) - kvaVar.getTop()) != null) {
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
        int i = wtb.Xc;
        rtb rtbVar = this.n;
        int a = a(wtb.v0(i, rtbVar));
        kva kvaVar = this.a;
        kvaVar.setLinkTextColor(a);
        kvaVar.setTextColor(wtb.v0(wtb.G6, rtbVar));
        kvaVar.invalidate();
        int a2 = a(wtb.v0(i, rtbVar));
        yqb yqbVar = this.b;
        yqbVar.setLinkTextColor(a2);
        int i2 = wtb.z6;
        yqbVar.setTextColor(wtb.v0(i2, rtbVar));
        this.c.setTextColor(wtb.v0(i2, rtbVar));
        yqbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public zqb(rtb rtbVar, Context context, boolean z) {
        this(23, rtbVar, context, z, false);
    }
}
