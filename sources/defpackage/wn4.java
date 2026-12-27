package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wn4 extends oa {
    public final Context d;
    public final zn4 e;

    public wn4(zn4 zn4Var, Context context) {
        this.e = zn4Var;
        this.d = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 0 && i != 2 && i != 5 && i != 9 && i != 11) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.T.size();
    }

    @Override
    public final int d(int i) {
        rn4 rn4Var = (rn4) this.e.T.get(i);
        if (rn4Var == null) {
            return 3;
        }
        return rn4Var.a;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        String M0;
        String M02;
        int i2;
        int i3;
        int i4;
        zn4 zn4Var = this.e;
        ArrayList arrayList = zn4Var.T;
        rn4 rn4Var = (rn4) arrayList.get(i);
        if (rn4Var != null) {
            int i5 = i + 1;
            boolean z2 = false;
            if (i5 < arrayList.size() && (i4 = ((rn4) arrayList.get(i5)).a) != 3 && i4 != 6) {
                z = true;
            } else {
                z = false;
            }
            int i6 = pp9Var.f;
            View view = pp9Var.a;
            if (i6 != 0) {
                if (i6 != 1) {
                    int i7 = -1;
                    if (i6 != 4) {
                        switch (i6) {
                            case 6:
                                ((xod) view).setText(rn4Var.d);
                                return;
                            case 7:
                                ((tn4) view).e(rn4Var.m, z);
                                return;
                            case 8:
                                in4 in4Var = (in4) view;
                                if (in4Var.c != z) {
                                    in4Var.c = z;
                                    in4Var.setWillNotDraw(!z);
                                    return;
                                }
                                return;
                            case 9:
                                pn4 pn4Var = (pn4) view;
                                zn4Var.M = pn4Var;
                                pn4Var.e(ao.cloneSpans(zn4Var.x, -1, pn4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                                pn4 pn4Var2 = zn4Var.M;
                                if (zn4Var.getUserConfig().p()) {
                                    i7 = zn4Var.I;
                                }
                                pn4Var2.d(i7, false);
                                zn4Var.M.setText(qo6.M0(2131750540, null));
                                return;
                            case 10:
                                uk8 uk8Var = (uk8) view;
                                uk8Var.setCloseAsLock(!zn4Var.getUserConfig().p());
                                if (zn4Var.getUserConfig().p()) {
                                    i7 = zn4Var.I;
                                }
                                uk8Var.a(i7, false);
                                uk8Var.setOnColorClick(new pw1(this, uk8Var, (byte) 24));
                                return;
                            case 11:
                                qn4 qn4Var = (qn4) view;
                                zn4Var.N = qn4Var;
                                qn4Var.setText(rn4Var.d);
                                mk mkVar = qn4Var.r;
                                mkVar.setText(rn4Var.e);
                                mkVar.setOnClickListener(rn4Var.c);
                                return;
                            default:
                                return;
                        }
                    }
                    gn4 gn4Var = (gn4) view;
                    boolean z3 = rn4Var.l;
                    ImageView imageView = gn4Var.a;
                    TextView textView = gn4Var.b;
                    if (z3) {
                        i2 = ord.k7;
                    } else {
                        i2 = ord.i6;
                    }
                    qsd.s(imageView, i2, null, PorterDuff.Mode.MULTIPLY);
                    if (z3) {
                        i3 = ord.j7;
                    } else {
                        i3 = ord.k6;
                    }
                    qsd.X(textView, i3, null);
                    int i8 = rn4Var.k;
                    String str = rn4Var.d;
                    ImageView imageView2 = gn4Var.a;
                    if (!qo6.a0) {
                        i7 = 1;
                    }
                    if (i8 == 0) {
                        imageView2.setVisibility(8);
                    } else {
                        imageView2.setVisibility(0);
                        imageView2.setImageResource(i8);
                    }
                    float f = 72.0f;
                    if (qo6.a0) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams.rightMargin = an.M(f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        if (i8 == 0) {
                            f = 24.0f;
                        }
                        marginLayoutParams2.leftMargin = an.M(f);
                    }
                    textView.setText(str);
                    if (!z && i8 != 0) {
                        z2 = true;
                    }
                    Boolean bool = gn4Var.e;
                    if (bool == null || bool.booleanValue() != z2) {
                        gn4Var.e = Boolean.valueOf(z2);
                        float f2 = 0.0f;
                        if (gn4Var.c == i8) {
                            textView.clearAnimation();
                            ViewPropertyAnimator animate = textView.animate();
                            if (z2) {
                                f2 = an.M(i7 * (-7));
                            }
                            animate.translationX(f2).setDuration(180L).setInterpolator(d93.h).start();
                        } else {
                            if (z2) {
                                f2 = an.M(i7 * (-7));
                            }
                            textView.setTranslationX(f2);
                        }
                    }
                    gn4Var.d = z;
                    gn4Var.setWillNotDraw(!z);
                    gn4Var.c = i8;
                    return;
                }
                jfe jfeVar = (jfe) view;
                String str2 = rn4Var.i;
                if (str2 != null) {
                    jfeVar.d(str2, rn4Var.d, null, z);
                    return;
                }
                long j = rn4Var.h;
                if (j > 0) {
                    TLRPC.User b2 = zn4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        if (b2.bot) {
                            M02 = qo6.M0(2131753111, null);
                        } else if (b2.contact) {
                            M02 = qo6.M0(2131750715, null);
                        } else {
                            M02 = qo6.M0(2131750642, null);
                        }
                        jfeVar.d(b2, null, M02, z);
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = zn4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (yg2.Y(O0)) {
                        M0 = qo6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = yg2.V(O0);
                        int i9 = O0.participants_count;
                        if (V) {
                            M0 = qo6.H(',', "Subscribers", i9);
                        } else {
                            M0 = qo6.H(',', "Members", i9);
                        }
                    } else if (!yg2.t0(O0)) {
                        if (yg2.T(O0) && !O0.megagroup) {
                            M0 = qo6.M0(2131752258, null);
                        } else {
                            M0 = qo6.M0(2131748280, null);
                        }
                    } else if (yg2.T(O0) && !O0.megagroup) {
                        M0 = qo6.M0(2131752247, null);
                    } else {
                        M0 = qo6.M0(2131748277, null);
                    }
                    jfeVar.d(O0, null, M0, z);
                    return;
                }
                return;
            }
            or5 or5Var = (or5) view;
            boolean z4 = rn4Var.f;
            String str3 = rn4Var.d;
            if (z4) {
                or5Var.setText(zn4.M0(0, str3, false));
            } else {
                or5Var.setText(str3);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        int i2;
        jfe jfeVar;
        int i3;
        int i4;
        float f;
        float f2;
        View view;
        int i5;
        int i6;
        krd krdVar2;
        krd krdVar3;
        Context context = this.d;
        zn4 zn4Var = this.e;
        switch (i) {
            case 0:
                view = new or5(context, 22);
                jfeVar = view;
                break;
            case 1:
                jfe jfeVar2 = new jfe(context, 6, 0, false);
                jfeVar2.setSelfAsSavedMessages(true);
                jfeVar = jfeVar2;
                break;
            case 2:
                String M0 = qo6.M0(2131750655, null);
                krdVar = ((e) zn4Var).resourceProvider;
                ?? e04Var = new e04(this.d, (b6b) zn4Var.fragmentView, M0, false, 12, krdVar);
                zn4Var.O = e04Var;
                e04Var.r = false;
                e04Var.s = true;
                b04 b04Var = e04Var.b;
                b04Var.getEditText().setEmojiColor(Integer.valueOf(zn4Var.getThemedColor(ord.xi)));
                b04Var.setEmojiViewCacheType(25);
                b04Var.setText(zn4Var.x);
                i2 = ((e) zn4Var).currentAccount;
                pn.r(i2, zn4Var.y);
                o04 editText = b04Var.getEditText();
                editText.addTextChangedListener(new ak());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(an.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                b04Var.getEditText().setImeOptions(268435462);
                jfeVar = e04Var;
                break;
            case 3:
                jfeVar = new iva(context, (de9) null);
                break;
            case 4:
                ?? frameLayout = new FrameLayout(context);
                frameLayout.d = true;
                frameLayout.e = null;
                ImageView imageView = new ImageView(context);
                frameLayout.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                int i7 = 3;
                if (qo6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                frameLayout.addView(imageView, tzg.d(24, 24.0f, i3 | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i8 = 24;
                if (qo6.a0) {
                    i4 = 24;
                    i8 = 0;
                } else {
                    i4 = 0;
                }
                textView.setPadding(i4, 0, i8, 0);
                if (qo6.a0) {
                    i7 = 5;
                }
                textView.setGravity(i7);
                boolean z = qo6.a0;
                if (z) {
                    f = 0.0f;
                } else {
                    f = 72.0f;
                }
                if (z) {
                    f2 = 72.0f;
                } else {
                    f2 = 0.0f;
                }
                frameLayout.addView(textView, tzg.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
                jfeVar = frameLayout;
                break;
            case 5:
                me meVar = new me(context, (byte) 22);
                ?? imageView2 = new ImageView(context);
                meVar.b = imageView2;
                imageView2.f(2131624016, 100, 100, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                meVar.addView((View) imageView2, tzg.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new pk3(meVar, (byte) 15));
                view = meVar;
                jfeVar = view;
                break;
            case 6:
            default:
                jfeVar = new xod(context);
                break;
            case 7:
                i5 = ((e) zn4Var).currentAccount;
                jfeVar = new vn4(this, this.d, zn4Var, i5, zn4Var.r.a);
                break;
            case 8:
                jfeVar = new in4(context);
                break;
            case 9:
                jfeVar = new pn4(zn4Var, context);
                break;
            case 10:
                Activity parentActivity = zn4Var.getParentActivity();
                i6 = ((e) zn4Var).currentAccount;
                krdVar2 = ((e) zn4Var).resourceProvider;
                jfeVar = new uk8(2, i6, krdVar2, parentActivity);
                break;
            case 11:
                krdVar3 = ((e) zn4Var).resourceProvider;
                jfeVar = new qn4(context, krdVar3);
                break;
        }
        return new pp9(jfeVar);
    }

    @Override
    public final void y(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 2 && i == 9) {
            zn4 zn4Var = this.e;
            ((pn4) pp9Var.a).e(ao.cloneSpans(zn4Var.x, -1, zn4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
        }
    }

    @Override
    public final void z(pp9 pp9Var) {
        if (pp9Var.f == 2) {
            e04 e04Var = (e04) pp9Var.a;
            e04Var.b.m(true);
            e04Var.b.l();
        }
    }
}
