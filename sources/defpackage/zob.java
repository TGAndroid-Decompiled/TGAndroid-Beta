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
public class zob extends FrameLayout implements qrb {
    public final nta a;
    public final yob b;
    public final yob c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final trb n;

    public zob(int i, trb trbVar, Context context, boolean z, boolean z2) {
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
        this.n = trbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        nta ntaVar = new nta(trbVar, context, true);
        this.a = ntaVar;
        ntaVar.setOnLinkLongPressListener(new u86(this) {
            public final zob b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zob zobVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zobVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        ntaVar.setTextSize(1, 16.0f);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ntaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(hl.M(60.0f));
        } else {
            ntaVar.setLines(1);
            ntaVar.setMaxLines(1);
            ntaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ntaVar.setEllipsize(truncateAt);
        ntaVar.setImportantForAccessibility(2);
        ntaVar.setPadding(hl.M(6.0f), hl.M(2.0f), hl.M(6.0f), hl.M(5.0f));
        if (xd6.a0) {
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
        addView(ntaVar, rwe.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        yob yobVar = new yob(this, context, trbVar, (byte) 0);
        this.b = yobVar;
        yobVar.setOnLinkLongPressListener(new u86(this) {
            public final zob b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zob zobVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zobVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(hl.M(60.0f));
        } else {
            yobVar.setLines(1);
            yobVar.setSingleLine(true);
        }
        yobVar.setTextSize(1, 13.0f);
        if (xd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        yobVar.setGravity(i4);
        yobVar.setImportantForAccessibility(2);
        yobVar.setEllipsize(truncateAt);
        yobVar.setPadding(0, hl.M(1.0f), 0, hl.M(6.0f));
        boolean z4 = xd6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(yobVar, rwe.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(yobVar, rwe.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        yob yobVar2 = new yob(this, context, trbVar, (byte) 1);
        this.c = yobVar2;
        yobVar2.setOnLinkLongPressListener(new u86(this) {
            public final zob b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                zob zobVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(zobVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                zobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(zobVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(hl.M(60.0f));
        } else {
            yobVar2.setLines(1);
            yobVar2.setSingleLine(true);
        }
        yobVar2.setTextSize(1, 13.0f);
        if (xd6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        yobVar2.setGravity(i6);
        yobVar2.setImportantForAccessibility(2);
        yobVar2.setEllipsize(truncateAt);
        yobVar2.setPadding(0, hl.M(1.0f), 0, hl.M(6.0f));
        boolean z5 = xd6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(yobVar2, rwe.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(yobVar2, rwe.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rwe.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!xd6.a0 && drawable != null) {
            M = hl.M(58.0f);
        } else {
            M = hl.M(23.0f);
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
            int M2 = hl.M(48.0f);
            int i2 = xrb.i6;
            trb trbVar = this.n;
            hf0 h0 = xrb.h0(M2, 0, xrb.v0(i2, trbVar));
            rsb M3 = vsb.M(i2);
            imageView.setBackground(h0);
            vsb.j(imageView, h0, null, M3, trbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = hl.M(23.0f);
        if (drawable != null) {
            i = hl.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = xd6.a0;
        nta ntaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) ntaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) ntaVar.getLayoutParams()).rightMargin = i3;
        }
        ntaVar.requestLayout();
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
        yob yobVar = this.c;
        yobVar.setVisibility(0);
        yobVar.setText(str2);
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
            trb trbVar = this.n;
            if (trbVar != null) {
                paint = trbVar.d("paintDivider");
            } else {
                paint = xrb.j0;
            }
            if (paint == null) {
                paint = xrb.j0;
            }
            Paint paint2 = paint;
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(hl.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        yob yobVar = this.b;
        ClickableSpan b = yobVar.b(((int) motionEvent.getX()) - yobVar.getLeft(), ((int) motionEvent.getY()) - yobVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            nta ntaVar = this.a;
            if (ntaVar.a(((int) motionEvent.getX()) - ntaVar.getLeft(), ((int) motionEvent.getY()) - ntaVar.getTop()) != null) {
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
        int i = xrb.Xc;
        trb trbVar = this.n;
        int a = a(xrb.v0(i, trbVar));
        nta ntaVar = this.a;
        ntaVar.setLinkTextColor(a);
        ntaVar.setTextColor(xrb.v0(xrb.G6, trbVar));
        ntaVar.invalidate();
        int a2 = a(xrb.v0(i, trbVar));
        yob yobVar = this.b;
        yobVar.setLinkTextColor(a2);
        int i2 = xrb.z6;
        yobVar.setTextColor(xrb.v0(i2, trbVar));
        this.c.setTextColor(xrb.v0(i2, trbVar));
        yobVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public zob(trb trbVar, Context context, boolean z) {
        this(23, trbVar, context, z, false);
    }
}
