package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yw6 extends FrameLayout implements e8c {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public xw6 P;
    public final int Q;
    public final hqb R;
    public boolean S;
    public final ww6 a;
    public final p5b b;
    public final p5b c;
    public final h8c d;
    public final le0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    public yw6(int i, int i2, h8c h8cVar, Context context, boolean z) {
        super(context);
        int i3;
        float f;
        int i4;
        int i5;
        float f2;
        int i6;
        int i7;
        float f3;
        this.O = -1;
        this.Q = hwc.w0;
        this.R = new hqb(null, false);
        this.d = h8cVar;
        this.L = l8c.u0(l8c.s6, h8cVar);
        this.M = l8c.u0(l8c.h6, h8cVar);
        this.N = i2;
        this.e = new le0((h8c) null);
        ww6 ww6Var = new ww6(this, context, h8cVar);
        this.a = ww6Var;
        ww6Var.setRoundRadius(cn.M(23.0f));
        boolean z2 = xo6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i8 = i3 | 48;
        if (z2) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        addView(ww6Var, mgf.d(46, 46.0f, i8, f, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setTextSize(17);
        p5bVar.setTypeface(cn.o());
        if (xo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        p5bVar.setGravity(i4 | 48);
        boolean z3 = xo6.a0;
        if (z3) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i9 = i5 | 48;
        if (z3) {
            f2 = 46.0f;
        } else {
            f2 = i2 + 68;
        }
        addView(p5bVar, mgf.d(-1, 20.0f, i9, f2, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        j38.i(p5bVar);
        p5b p5bVar2 = new p5b(context);
        this.c = p5bVar2;
        p5bVar2.setTextSize(14);
        if (xo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        p5bVar2.setGravity(i6 | 48);
        boolean z4 = xo6.a0;
        if (z4) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        int i10 = i7 | 48;
        if (z4) {
            f3 = 28.0f;
        } else {
            f3 = i2 + 68;
        }
        addView(p5bVar2, mgf.d(-1, 20.0f, i10, f3, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i11 = l8c.Ei;
            l4a d0 = l8c.d0(l8c.u0(i11, h8cVar), 1, -1);
            j9c M = n9c.M(i11);
            imageView.setBackground(d0);
            n9c.j(imageView, d0, null, M, h8cVar);
            imageView.setImageResource(2131231253);
            n9c.s(imageView, l8c.Di, h8cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, mgf.e(60, 64, (xo6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new e95(this, (byte) 29));
            imageView.setContentDescription(xo6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (!this.S) {
            int i = l8c.s6;
            h8c h8cVar = this.d;
            int u0 = l8c.u0(i, h8cVar);
            int u02 = l8c.u0(l8c.h6, h8cVar);
            if (u0 == this.L && u02 == this.M) {
                return;
            }
            p5b p5bVar = this.c;
            if (p5bVar != null) {
                int textColor = p5bVar.getTextColor();
                if (textColor == this.L) {
                    p5bVar.setTextColor(u0);
                } else if (textColor == this.M) {
                    p5bVar.setTextColor(u02);
                }
            }
            this.L = u0;
            this.M = u02;
        }
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        float f2;
        int i5;
        int i6;
        int i7;
        float f3;
        int i8;
        int i9;
        float f4;
        p5b p5bVar = this.c;
        p5b p5bVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            p5bVar2.l("", false);
            p5bVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        int i10 = 3;
        byte b = this.N;
        int i11 = 28;
        if (imageView != null) {
            boolean c = this.P.c(this, false);
            if (c) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            imageView.setVisibility(i5);
            boolean z3 = xo6.a0;
            if (z3) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            int i12 = i6 | 48;
            if (z3) {
                if (c) {
                    i7 = 46;
                } else {
                    i7 = 28;
                }
            } else {
                i7 = b + 68;
            }
            float f5 = i7;
            if (charSequence2 != null && charSequence2.length() <= 0) {
                f3 = 20.5f;
            } else {
                f3 = 11.5f;
            }
            if (xo6.a0) {
                i8 = b + 68;
            } else if (c) {
                i8 = 46;
            } else {
                i8 = 28;
            }
            p5bVar2.setLayoutParams(mgf.d(-1, 20.0f, i12, f5, f3, i8, 0.0f));
            boolean z4 = xo6.a0;
            if (z4) {
                i10 = 5;
            }
            int i13 = i10 | 48;
            if (z4) {
                if (c) {
                    i9 = 46;
                } else {
                    i9 = 28;
                }
            } else {
                i9 = b + 68;
            }
            float f6 = i9;
            if (z4) {
                f4 = b + 68;
            } else {
                if (c) {
                    i11 = 46;
                }
                f4 = i11;
            }
            p5bVar.setLayoutParams(mgf.d(-1, 20.0f, i13, f6, 34.5f, f4, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                if (imageView2.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = xo6.a0;
                if (z5) {
                    i = 5;
                } else {
                    i = 3;
                }
                int i14 = i | 48;
                if (z5) {
                    if (z2) {
                        i2 = 54;
                    } else {
                        i2 = 28;
                    }
                } else {
                    i2 = b + 68;
                }
                float f7 = i2;
                if (charSequence2 != null && charSequence2.length() <= 0) {
                    f = 20.5f;
                } else {
                    f = 11.5f;
                }
                if (xo6.a0) {
                    i3 = b + 68;
                } else if (z2) {
                    i3 = 54;
                } else {
                    i3 = 28;
                }
                p5bVar2.setLayoutParams(mgf.d(-1, 20.0f, i14, f7, f, i3, 0.0f));
                boolean z6 = xo6.a0;
                if (z6) {
                    i10 = 5;
                }
                int i15 = i10 | 48;
                if (z6) {
                    if (z2) {
                        i4 = 54;
                    } else {
                        i4 = 28;
                    }
                } else {
                    i4 = b + 68;
                }
                float f8 = i4;
                if (z6) {
                    f2 = b + 68;
                } else {
                    if (z2) {
                        i11 = 54;
                    }
                    f2 = i11;
                }
                p5bVar.setLayoutParams(mgf.d(-1, 20.0f, i15, f8, 34.5f, f2, 0.0f));
            }
        }
        this.J = z;
        setWillNotDraw(true ^ z);
        d(0);
    }

    public final void d(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yw6.d(int):void");
    }

    public yg0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public hqb getStoryAvatarParams() {
        return this.R;
    }

    public TL_stories.StoryItem getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        return 0L;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        Paint paint;
        if (this.J) {
            int i2 = this.O;
            if (i2 >= 0) {
                l8c.i0.setColor(l8c.u0(i2, this.d));
            }
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(68.0f);
            } else {
                i = 0;
            }
            float f2 = measuredWidth - i;
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.O >= 0) {
                paint = l8c.i0;
            } else {
                paint = l8c.h0;
            }
            canvas.drawLine(f, measuredHeight, f2, measuredHeight2, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.J ? 1 : 0), 1073741824));
    }

    public void setCustomImageVisible(boolean z) {
        int i;
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public void setCustomRightImage(int i) {
        int i2;
        ImageView imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setImageResource(i);
        this.h.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(this.h, l8c.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        ImageView imageView2 = this.h;
        if (xo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView2, mgf.e(52, 64, i2 | 48));
    }

    public void setDelegate(xw6 xw6Var) {
        this.P = xw6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        p5b p5bVar = this.b;
        n9c.q(p5bVar);
        p5bVar.setTextColor(i);
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
