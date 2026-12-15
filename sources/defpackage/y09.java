package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class y09 extends cg9 {
    public final k09 c;
    public final Context d;
    public final HashMap e = new HashMap();
    public final ProfileActivity f;

    public y09(ProfileActivity profileActivity, Context context) {
        this.f = profileActivity;
        this.c = profileActivity.O5;
        this.d = context;
    }

    @Override
    public final void A(eh9 eh9Var) {
        int b = eh9Var.b();
        ProfileActivity profileActivity = this.f;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        ProfileActivity profileActivity = this.f;
        if (profileActivity.g3 != -1) {
            int b = eh9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.o4) {
                return false;
            }
        } else {
            View view = eh9Var.a;
            if (view instanceof alc) {
                Object currentObject = ((alc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && rlc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = eh9Var.f;
            if (i == 1 || i == 5 || i == 7 || i == 11 || i == 31 || i == 28 || i == 12 || i == 13 || i == 9 || i == 10 || i == 25 || i == 32) {
                return false;
            }
        }
        return true;
    }

    public final CharSequence E(String str, ArrayList arrayList, String str2) {
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int i = 0;
            while (i < arrayList2.size()) {
                if (!((TLRPC.TL_username) arrayList2.get(i)).active || (str != null && str.equals(((TLRPC.TL_username) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(o40.j("@", tL_username.username));
                    HashMap hashMap = this.e;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        q09 q09Var = new q09(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, q09Var);
                        clickableSpan = q09Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new es4(cyb.Rc, this.c), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = hi6.M0(2131743226, null);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf("%1$s");
                if (indexOf >= 0) {
                    spannableStringBuilder2.replace(indexOf, indexOf + 4, (CharSequence) spannableStringBuilder);
                }
                return spannableStringBuilder2;
            }
        }
        return str2;
    }

    public final int F(int i) {
        return cyb.u0(i, this.f.O5);
    }

    @Override
    public final int b() {
        return this.f.O2;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.f;
        if (i != profileActivity.E3 && i != profileActivity.w4 && i != profileActivity.f3 && i != profileActivity.T2 && i != profileActivity.q3 && i != profileActivity.v3 && i != profileActivity.q4) {
            if (i != profileActivity.H3 && i != profileActivity.J3 && i != profileActivity.U2 && i != profileActivity.V2) {
                if (i != profileActivity.M3 && i != profileActivity.W2) {
                    if (i == profileActivity.I3) {
                        return 30;
                    }
                    if (i != profileActivity.K3 && i != profileActivity.L3 && i != profileActivity.X2) {
                        if (i != profileActivity.t4 && i != profileActivity.u4 && i != profileActivity.W3 && i != profileActivity.Y3 && i != profileActivity.X3 && i != profileActivity.A4 && i != profileActivity.B4 && i != profileActivity.C4 && i != profileActivity.D4 && i != profileActivity.J4 && i != profileActivity.z4 && i != profileActivity.P4 && i != profileActivity.O4 && i != profileActivity.V3 && i != profileActivity.g3 && i != profileActivity.i3 && i != profileActivity.h3 && i != profileActivity.j3 && i != profileActivity.k3 && i != profileActivity.r3 && i != profileActivity.o3 && i != profileActivity.l3 && i != profileActivity.n3 && i != profileActivity.s3 && i != profileActivity.t3 && i != profileActivity.w3 && i != profileActivity.x3 && i != profileActivity.y3 && i != profileActivity.z3 && i != profileActivity.P2 && i != profileActivity.d4 && i != profileActivity.b4 && i != profileActivity.a4 && i != profileActivity.m3 && i != profileActivity.j4 && i != profileActivity.i4 && i != profileActivity.E4 && i != profileActivity.F4 && i != profileActivity.G4) {
                            i2 = profileActivity.botPermissionLocation;
                            if (i != i2) {
                                i3 = profileActivity.botPermissionBiometry;
                                if (i != i3) {
                                    i4 = profileActivity.botPermissionEmojiStatus;
                                    if (i != i4 && i != profileActivity.h4) {
                                        if (i == profileActivity.N3) {
                                            return 5;
                                        }
                                        if (i == profileActivity.O3) {
                                            return 6;
                                        }
                                        if (i == profileActivity.R3) {
                                            return 20;
                                        }
                                        if (i != profileActivity.Q4 && i != profileActivity.K4 && i != profileActivity.p4 && i != profileActivity.v4 && i != profileActivity.e3 && i != profileActivity.p3 && i != profileActivity.u3 && i != profileActivity.Q2 && i != profileActivity.c3 && i != profileActivity.Y2 && i != profileActivity.k4 && i != profileActivity.Z3 && i != profileActivity.c4 && i != profileActivity.S2 && i != profileActivity.a3 && i != profileActivity.I4 && i != profileActivity.s4 && i != profileActivity.H4 && i != profileActivity.n4) {
                                            if (i >= profileActivity.x4 && i < profileActivity.y4) {
                                                return 8;
                                            }
                                            if (i == profileActivity.B3) {
                                                return 11;
                                            }
                                            if (i == profileActivity.C3) {
                                                return 31;
                                            }
                                            if (i == profileActivity.D3) {
                                                return 12;
                                            }
                                            if (i == profileActivity.N4) {
                                                return 13;
                                            }
                                            if (i == profileActivity.A3) {
                                                return 14;
                                            }
                                            if (i != profileActivity.d3 && i != profileActivity.b3 && i != profileActivity.Z2) {
                                                if (i == profileActivity.e4) {
                                                    return 17;
                                                }
                                                if (i == profileActivity.f4) {
                                                    return 18;
                                                }
                                                if (i == profileActivity.g4) {
                                                    return 24;
                                                }
                                                if (i == profileActivity.Q3) {
                                                    return 21;
                                                }
                                                if (i == profileActivity.P3) {
                                                    return 22;
                                                }
                                                if (i == profileActivity.R2) {
                                                    return 23;
                                                }
                                                if (i == profileActivity.l4) {
                                                    return 25;
                                                }
                                                if (i != profileActivity.S3 && i != profileActivity.U3) {
                                                    if (i == profileActivity.m4) {
                                                        return 32;
                                                    }
                                                    if (i == profileActivity.o4) {
                                                        return 33;
                                                    }
                                                    if (i == profileActivity.T3) {
                                                        return 27;
                                                    }
                                                    if (i != profileActivity.F3 && i != profileActivity.G3) {
                                                        return 0;
                                                    }
                                                    return 28;
                                                }
                                                return 26;
                                            }
                                            return 15;
                                        }
                                        return 7;
                                    }
                                    return 4;
                                }
                                return 4;
                            }
                            return 4;
                        }
                        return 4;
                    }
                    return 3;
                }
                return 19;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.eh9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y09.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        boolean z2;
        mvb cx7Var;
        gvb gvbVar;
        int i2;
        float f;
        View u09Var;
        s09 s09Var;
        int i3 = 1;
        ProfileActivity profileActivity = this.f;
        Context context = this.d;
        k09 k09Var = this.c;
        switch (i) {
            case 1:
                gvbVar = new vl5(this.d, cyb.F6, 18, 7, false, k09Var);
                cx7Var = gvbVar;
                break;
            case 2:
            case 19:
            case 30:
                if (i == 30) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 19) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gvb gvbVar2 = new gvb(18, k09Var, this.d, z, z2);
                gvbVar2.setContentDescriptionValueFirst(true);
                gvbVar = gvbVar2;
                cx7Var = gvbVar;
                break;
            case 3:
                s09 s09Var2 = new s09(this, context, profileActivity, k09Var);
                profileActivity.B6 = s09Var2;
                s09Var = s09Var2;
                cx7Var = s09Var;
                break;
            case 4:
                s09Var = new cb2(this, context, k09Var);
                cx7Var = s09Var;
                break;
            case 5:
                View gs3Var = new gs3(context, k09Var);
                gs3Var.setPadding(bm.M(20.0f), bm.M(4.0f), 0, 0);
                cx7Var = gs3Var;
                break;
            case 6:
                cx7Var = new cx7(context, 18, 70, false, k09Var);
                break;
            case 7:
                cx7Var = new zla(context, (ps9) null);
                break;
            case 8:
                if (profileActivity.z4 == -1) {
                    i2 = 9;
                } else {
                    i2 = 6;
                }
                gvbVar = new alc(i2, 0, k09Var, this.d, true, false);
                cx7Var = gvbVar;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                mvb mvbVar = new mvb(10, k09Var, context);
                mvbVar.getTextView().setGravity(1);
                ezb.X(mvbVar.getTextView(), cyb.u6, k09Var);
                mvbVar.getTextView().setMovementMethod(null);
                mvbVar.setText(bm.D0());
                mvbVar.getTextView().setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                cx7Var = mvbVar;
                break;
            case 11:
            case 31:
                if (i == 31) {
                    f = 12.0f;
                } else {
                    f = 6.0f;
                }
                u09Var = new u09(context, bm.M(f));
                u09Var.setTag(-33024);
                cx7Var = u09Var;
                break;
            case 12:
                u09Var = new v09(this, context);
                u09Var.setBackground(new ColorDrawable(0));
                u09Var.setTag(-33024);
                cx7Var = u09Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view = profileActivity.O;
                view.setTag(-33024);
                cx7Var = view;
                break;
            case 15:
                s09Var = new x09(this, context, k09Var);
                cx7Var = s09Var;
                break;
            case 17:
                cx7Var = new mvb(context, k09Var);
                break;
            case 18:
            case 24:
                if (i == 18) {
                    i3 = 0;
                }
                cx7Var = new f49(context, i3, k09Var);
                break;
            case 20:
                cx7Var = new avb(18, k09Var, context, false);
                break;
            case 21:
                cx7Var = new v39(context, k09Var);
                break;
            case 22:
                cx7Var = new q39(context, k09Var);
                break;
            case 23:
                cx7Var = new z19(profileActivity, k09Var);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                o61 o61Var = new o61(k09Var, context, true);
                o61Var.f();
                o61Var.i(hi6.M0(2131746350, null), false, true);
                o61Var.setOnClickListener(new m09(this, (byte) 0));
                frameLayout.addView(o61Var, h3f.d(-1, 48.0f, 119, 18.0f, 14.0f, 18.0f, 14.0f));
                s09Var = frameLayout;
                cx7Var = s09Var;
                break;
            case 26:
                cx7Var = new mvb(context, k09Var);
                break;
            case 27:
                cx7Var = new cc(context, k09Var);
                break;
            case 28:
                View n82Var = new n82(context, (byte) 21);
                n82Var.setTag(-33024);
                cx7Var = n82Var;
                break;
            case 32:
                cx7Var = new l19(profileActivity, context);
                break;
            case 33:
                cx7Var = new lq2(context, k09Var);
                break;
        }
        if (i != 13) {
            cx7Var.setLayoutParams(new qg9(-1, -2));
        }
        return new eh9(cx7Var);
    }

    @Override
    public final void y(eh9 eh9Var) {
        View view = eh9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof gvb) {
            ((gvb) view).a.setLoading(profileActivity.o5);
            ((gvb) view).b.setLoading(profileActivity.o5);
        }
    }

    @Override
    public final void z(eh9 eh9Var) {
        View view = eh9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}
