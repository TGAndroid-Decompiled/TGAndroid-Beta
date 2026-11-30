package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class yva implements View.OnClickListener {
    public final byte a;
    public final jwa b;

    public yva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override
    public final void onClick(View view) {
        TL_stars.StarGift starGift;
        TL_stars.StarGift starGift2;
        TL_stars.StarGift starGift3;
        hwa hwaVar;
        byte b = this.a;
        boolean z = true;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                if (jwaVar.Q.getAlpha() >= 1.0f) {
                    jwaVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (jwaVar.Q.getAlpha() >= 1.0f) {
                    jwaVar.h0.run();
                    return;
                }
                return;
            case 2:
                jwaVar.b((zva) view);
                return;
            case 3:
                jwaVar.b((zva) view);
                return;
            case 4:
                jwa jwaVar2 = this.b;
                LinearLayout linearLayout = jwaVar2.H;
                hwa[] hwaVarArr = jwaVar2.n;
                if (jwaVar2.getAlpha() >= 1.0f && !jwaVar2.i0) {
                    if (jwaVar2.k0) {
                        jwaVar2.a(jwaVar2.a0, jwaVar2.b0, jwaVar2.c0, jwaVar2.d0);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (hwa hwaVar2 : hwaVarArr) {
                        if (hwaVar2 != null) {
                            TL_stars.StarGift starGift4 = hwaVar2.h;
                            if (starGift4 != null) {
                                starGift3 = starGift4;
                            } else {
                                starGift3 = null;
                            }
                            if (starGift3 != null) {
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                arrayList.add(starGift4);
                            }
                        }
                    }
                    if (!arrayList.isEmpty() && jwaVar2.f0 != null) {
                        TextView textView = jwaVar2.L;
                        jwaVar2.i0 = true;
                        jwaVar2.k0 = false;
                        jh5 jh5Var = jwaVar2.U;
                        if (jh5Var != null) {
                            jh5Var.f(true);
                            jwaVar2.U = null;
                        }
                        textView.setText("");
                        jwaVar2.M.setText(sc6.a0(null, null, 2131749714, bc.I0(jwaVar2.getGiftsSuccessChance())));
                        for (int i = 0; i < hwaVarArr.length; i++) {
                            hwa hwaVar3 = hwaVarArr[i];
                            if (hwaVar3 != null) {
                                hwaVar3.setClickable(false);
                                hwa hwaVar4 = hwaVarArr[i];
                                TL_stars.StarGift starGift5 = hwaVar4.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 == null) {
                                    hwaVar4.animate().alpha(0.0f).start();
                                }
                            }
                        }
                        int i2 = 0;
                        while (true) {
                            if (i2 < hwaVarArr.length) {
                                hwa hwaVar5 = hwaVarArr[i2];
                                if (hwaVar5 != null) {
                                    TL_stars.StarGift starGift6 = hwaVar5.h;
                                    if (starGift6 != null) {
                                        starGift2 = starGift6;
                                    } else {
                                        starGift2 = null;
                                    }
                                    if (starGift2 != null) {
                                        if (starGift6 == null) {
                                            starGift6 = null;
                                        }
                                        textView.setText(starGift6.title + " #" + sc6.E(starGift6.num, ','));
                                    }
                                }
                                i2++;
                            }
                        }
                        jwaVar2.R.animate().alpha(0.0f).start();
                        linearLayout.animate().alpha(0.0f).start();
                        jwaVar2.S.animate().alpha(1.0f).start();
                        jwaVar2.Q.animate().alpha(0.25f).start();
                        jwaVar2.K.d();
                        ArrayList arrayList2 = new ArrayList();
                        for (hwa hwaVar6 : hwaVarArr) {
                            TL_stars.StarGift starGift7 = hwaVar6.h;
                            if (starGift7 != null) {
                                starGift = starGift7;
                            } else {
                                starGift = null;
                            }
                            if (starGift != null) {
                                if (starGift7 == null) {
                                    starGift7 = null;
                                }
                                arrayList2.add(starGift7);
                            }
                        }
                        jwaVar2.f0.a(arrayList2, new qb7(jwaVar2, arrayList2, (byte) 11), new epa(jwaVar2, (byte) 5));
                        return;
                    }
                    gl.C3(linearLayout);
                    return;
                }
                return;
            default:
                hwa hwaVar7 = (hwa) view;
                TL_stars.StarGift starGift8 = hwaVar7.h;
                if (starGift8 == null) {
                    starGift8 = null;
                }
                if (starGift8 != null && !hwaVar7.n) {
                    hwaVar7.a(null, true);
                    jwaVar.d(true);
                    return;
                }
                int i3 = 0;
                while (true) {
                    hwa[] hwaVarArr2 = jwaVar.n;
                    if (i3 < hwaVarArr2.length && (hwaVar = hwaVarArr2[i3]) != view) {
                        if (hwaVar != null) {
                            TL_stars.StarGift starGift9 = hwaVar.h;
                            if (starGift9 == null) {
                                starGift9 = null;
                            }
                            if (starGift9 != null) {
                                z = false;
                            }
                        }
                        i3++;
                    }
                }
                jwaVar.g0.a(new tw9(jwaVar, hwaVar7, (byte) 10), Boolean.valueOf(z));
                return;
        }
    }
}
