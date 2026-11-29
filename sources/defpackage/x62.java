package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class x62 extends c99 {
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList h = new ArrayList(8);
    public int n;
    public int r;
    public boolean s;
    public final ChatAttachAlertPhotoLayout w;

    public x62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z) {
        this.w = chatAttachAlertPhotoLayout;
        this.c = context;
        this.d = z;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final boolean E(u99 u99Var) {
        lu4 lu4Var;
        boolean isEmpty = ChatAttachAlertPhotoLayout.y1.isEmpty();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if ((!isEmpty || ((lu4Var = chatAttachAlertPhotoLayout.U0) != null && lu4Var.e.length > 0)) && chatAttachAlertPhotoLayout.b.L1 && b() > 30) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        lq6 M = M(i);
        if (M == null) {
            int i2 = this.r;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
            if (i <= i2) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.y1;
                if (!arrayList.isEmpty()) {
                    M = (lq6) arrayList.get(0);
                } else {
                    lu4 lu4Var = chatAttachAlertPhotoLayout.U0;
                    if (lu4Var != null) {
                        ou4[] ou4VarArr = lu4Var.e;
                        if (ou4VarArr.length > 0) {
                            M = ChatAttachAlertPhotoLayout.C1.M(ou4VarArr[0]);
                        }
                    }
                }
            } else {
                lu4 lu4Var2 = chatAttachAlertPhotoLayout.U0;
                if (lu4Var2 != null) {
                    ou4[] ou4VarArr2 = lu4Var2.e;
                    if (ou4VarArr2.length > 0) {
                        M = ChatAttachAlertPhotoLayout.C1.M(ou4VarArr2[ou4VarArr2.length - 1]);
                    }
                }
            }
        }
        if (M != null) {
            long j = M.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return nd6.e0(j, true);
        }
        return "";
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        float ceil = (((int) (Math.ceil(b() / chatAttachAlertPhotoLayout.N0) * measuredHeight)) - (u99Var.getMeasuredHeight() - currentActionBarHeight)) * f;
        float f2 = measuredHeight;
        iArr[0] = ((int) (ceil / f2)) * chatAttachAlertPhotoLayout.N0;
        int paddingTop = u99Var.getPaddingTop() + ((int) (ceil % f2)) + ((int) ((1.0f - f) * currentActionBarHeight));
        iArr[1] = paddingTop;
        if (iArr[0] == 0 && paddingTop < chatAttachAlertPhotoLayout.getListTopPadding()) {
            iArr[1] = chatAttachAlertPhotoLayout.getListTopPadding() + currentActionBarHeight;
        }
    }

    @Override
    public final float H(u99 u99Var) {
        byte b = this.w.N0;
        int ceil = (int) Math.ceil(this.n / b);
        if (u99Var.getChildCount() != 0) {
            int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
            View childAt = u99Var.getChildAt(0);
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                return Utilities.i((((S / b) * measuredHeight) - childAt.getTop()) / ((ceil * measuredHeight) - (u99Var.getMeasuredHeight() - a.getCurrentActionBarHeight())), 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    @Override
    public final void J(u99 u99Var) {
        lq6 lq6Var;
        this.s = false;
        int childCount = u99Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = u99Var.getChildAt(i);
            if (childAt instanceof ma8) {
                ma8 ma8Var = (ma8) childAt;
                if (ma8Var.s && (lq6Var = ma8Var.I) != null) {
                    lq6Var.j(ma8Var.w, false);
                }
            }
            childAt.invalidate();
        }
    }

    @Override
    public final void K() {
        this.s = true;
    }

    public final e99 L() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        ma8 ma8Var = new ma8(this.c, chatAttachAlertPhotoLayout.a);
        if (this == chatAttachAlertPhotoLayout.H) {
            ma8Var.setOutlineProvider(new dm0(this, (byte) 5));
            ma8Var.setClipToOutline(true);
        }
        ma8Var.setFastScrollDelegate(new yc1(this, (byte) 20));
        ma8Var.setDelegate(new h11(this, ma8Var, (byte) 26));
        return new xa9(ma8Var);
    }

    public final lq6 M(int i) {
        boolean z = this.f;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if (z && i > chatAttachAlertPhotoLayout.N0) {
            i--;
        }
        if (this.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            i--;
        }
        boolean z2 = ChatAttachAlertPhotoLayout.x1;
        return chatAttachAlertPhotoLayout.e0(i);
    }

    public final java.lang.Object[] N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x62.N():java.lang.Object[]");
    }

    @Override
    public final int b() {
        int i = 0;
        this.e = false;
        this.f = false;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        x62 x62Var = chatAttachAlertPhotoLayout.H;
        if (!chatAttachAlertPhotoLayout.w0) {
            return 1;
        }
        boolean z = chatAttachAlertPhotoLayout.Q0;
        if (z && this == x62Var) {
            return 2;
        }
        if (this.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            this.e = true;
            i = 1;
        }
        if (chatAttachAlertPhotoLayout.l1) {
            i++;
        }
        if (z && this == x62Var) {
            i++;
        }
        this.r = i;
        if (!z) {
            i += ChatAttachAlertPhotoLayout.y1.size();
            lu4 lu4Var = chatAttachAlertPhotoLayout.U0;
            if (lu4Var != null) {
                i += lu4Var.e.length;
            }
        }
        if (this.e && i > chatAttachAlertPhotoLayout.N0 && !chatAttachAlertPhotoLayout.P0) {
            this.f = true;
            i++;
        }
        if (this == x62Var) {
            i++;
        }
        this.n = i;
        return i;
    }

    @Override
    public final int d(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x62.d(int):int");
    }

    @Override
    public final void f() {
        int i;
        super.f();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        if (this == chatAttachAlertPhotoLayout.H) {
            g44 g44Var = chatAttachAlertPhotoLayout.I;
            if ((b() == 1 && !chatAttachAlertPhotoLayout.Q0 && chatAttachAlertPhotoLayout.U0 == null) || !chatAttachAlertPhotoLayout.w0) {
                i = 0;
            } else {
                i = 4;
            }
            g44Var.setVisibility(i);
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z6 = this.d;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 == 7) {
                        ((nu4) view).setUseAnEmojiVisible(chatAttachAlertPhotoLayout.l1);
                        return;
                    }
                    return;
                }
                ha8 ha8Var = (ha8) view;
                ha8Var.setItemSize(chatAttachAlertPhotoLayout.L0);
                if (!z6 || !chatAttachAlertPhotoLayout.P0 || i != 0) {
                    i3 = 1;
                }
                ha8Var.setType(i3);
                return;
            }
            ((ga8) view).setItemSize(chatAttachAlertPhotoLayout.L0);
            return;
        }
        if (this.f && i > chatAttachAlertPhotoLayout.N0) {
            i--;
        }
        if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            i--;
        }
        if (chatAttachAlertPhotoLayout.l1) {
            i--;
        }
        ma8 ma8Var = (ma8) view;
        if (this == chatAttachAlertPhotoLayout.H) {
            ma8Var.setItemSize(chatAttachAlertPhotoLayout.L0);
        } else {
            if (chatAttachAlertPhotoLayout.s.o) {
                z = true;
            } else {
                z = false;
            }
            ma8Var.setIsVertical(z);
        }
        if (o22Var.N2 == 0 && !o22Var.Q2 && !o22Var.B1) {
            ma8Var.getCheckBox().setVisibility(0);
        } else {
            ma8Var.getCheckBox().setVisibility(8);
        }
        lq6 e0 = chatAttachAlertPhotoLayout.e0(i);
        if (e0 == null) {
            return;
        }
        int i4 = e0.C;
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        if (hashMap.size() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z6 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i == b() - 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (o22Var != null && o22Var.c2) {
            z5 = true;
        } else {
            z5 = false;
        }
        ma8Var.d(e0, z2, z3, z4, z5);
        if ((o22Var.Z1 instanceof zv1) && o22Var.Q3) {
            ma8Var.b(ChatAttachAlertPhotoLayout.A1.indexOf(Integer.valueOf(i4)), hashMap.containsKey(Integer.valueOf(i4)), false);
        } else {
            ma8Var.b(-1, hashMap.containsKey(Integer.valueOf(i4)), false);
        }
        if (!chatAttachAlertPhotoLayout.x0 && e0.b) {
            ma8Var.setAlpha(0.3f);
        } else if (!chatAttachAlertPhotoLayout.y0 && !e0.b) {
            ma8Var.setAlpha(0.3f);
        } else {
            ma8Var.setAlpha(1.0f);
        }
        ma8Var.getImageView().setTag(Integer.valueOf(i));
        ma8Var.setTag(Integer.valueOf(i));
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.w;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        wqb wqbVar = chatAttachAlertPhotoLayout.a;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 7) {
                                if (i != 8) {
                                    ?? frameLayout = new FrameLayout(context);
                                    ImageView imageView = new ImageView(context);
                                    frameLayout.a = imageView;
                                    ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
                                    imageView.setScaleType(scaleType);
                                    int i2 = brb.aa;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    asb.s(imageView, i2, wqbVar, mode);
                                    frameLayout.addView(imageView, dve.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    ImageView imageView2 = new ImageView(context);
                                    frameLayout.b = imageView2;
                                    imageView2.setScaleType(scaleType);
                                    asb.s(imageView2, brb.ba, wqbVar, mode);
                                    frameLayout.addView(imageView2, dve.d(44, 44.0f, 17, 5.0f, 0.0f, 0.0f, 27.0f));
                                    TextView textView = new TextView(context);
                                    frameLayout.c = textView;
                                    asb.X(textView, brb.ca, wqbVar);
                                    textView.setTextSize(1, 12.0f);
                                    textView.setGravity(17);
                                    frameLayout.addView(textView, dve.d(-2, -2.0f, 17, 5.0f, 13.0f, 5.0f, 0.0f));
                                    frameLayout.d = hm.L(80.0f);
                                    return new xa9(frameLayout);
                                }
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                frameLayout2.setLayoutParams(new ja9(-1, hm.L(56.0f)));
                                c61 c61Var = new c61(wqbVar, context, true);
                                c61Var.setUseWrapContent(true);
                                c61Var.f();
                                c61Var.setPadding(hm.L(28.0f), 0, hm.L(28.0f), 0);
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c");
                                spannableStringBuilder.setSpan(new do2(2131230928, 0), 0, 1, 33);
                                spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) nd6.M0(2131750410, null));
                                c61Var.i(spannableStringBuilder, false, true);
                                frameLayout2.addView(c61Var, dve.d(-2, 44.0f, 81, 10.0f, 0.0f, 10.0f, 12.0f));
                                return new xa9(frameLayout2);
                            }
                            nu4 nu4Var = new nu4(context, o22Var.G3);
                            nu4Var.setLayoutParams(new ja9(-1, hm.L(400.0f)));
                            nu4Var.setGravity(17);
                            nu4Var.isClickable();
                            nu4Var.b.setOnClickListener(new jg3(new a62(chatAttachAlertPhotoLayout, (byte) 6), (byte) 22));
                            nu4Var.a.setOnClickListener(new jg3(new a62(chatAttachAlertPhotoLayout, (byte) 7), (byte) 23));
                            nu4Var.c.setOnClickListener(new sf3(nu4Var, new zf2(this, (byte) 18), (byte) 17));
                            return new xa9(nu4Var);
                        }
                        return new xa9(new View(context));
                    }
                    o22Var.getClass();
                    return new xa9(new w62(this, context));
                }
                return new xa9(new tb((byte) 5, context, this));
            }
            ?? view = new View(context);
            view.setFocusable(true);
            view.a = hm.L(0.0f);
            return new xa9(view);
        }
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            e99 e99Var = (e99) arrayList.get(0);
            arrayList.remove(0);
            return e99Var;
        }
        return L();
    }

    @Override
    public final void y(xa9 xa9Var) {
        if (xa9Var.a instanceof ga8) {
            this.w.R.i();
        }
    }
}
