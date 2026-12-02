package org.telegram.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class f0 extends lc9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.L0;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ThemeActivity themeActivity = this.e;
        if (i != themeActivity.b0 && i != themeActivity.L && i != themeActivity.c0 && i != themeActivity.Z && i != themeActivity.Q && i != themeActivity.R && i != themeActivity.N && i != themeActivity.M) {
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.w0 && i != themeActivity.C0 && i != themeActivity.I0) {
                if (i != themeActivity.s0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.o0 && i != themeActivity.l0 && i != themeActivity.K && i != themeActivity.K0 && i != themeActivity.A0 && i != themeActivity.D0 && i != themeActivity.E0 && i != themeActivity.F0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.j0 && i != themeActivity.x && i != themeActivity.m0 && i != themeActivity.k0 && i != themeActivity.u0 && i != themeActivity.x0 && i != themeActivity.J0 && i != themeActivity.G0 && i != themeActivity.H0) {
                            if (i == themeActivity.f0) {
                                return 6;
                            }
                            if (i != themeActivity.Y && i != themeActivity.H && i != themeActivity.F) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.E && i != themeActivity.t0) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.G) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.n0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.p0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.r0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.z0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.B0) {
                                                                                    if (i == themeActivity.v0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.y0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.q0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.I && i != themeActivity.J) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
                                                                                            }
                                                                                            return 1;
                                                                                        }
                                                                                        return 20;
                                                                                    }
                                                                                    return 19;
                                                                                }
                                                                                return 14;
                                                                            }
                                                                            return 14;
                                                                        }
                                                                        return 14;
                                                                    }
                                                                    return 14;
                                                                }
                                                                return 13;
                                                            }
                                                            return 12;
                                                        }
                                                        return 10;
                                                    }
                                                    return 10;
                                                }
                                                return 9;
                                            }
                                            return 7;
                                        }
                                        return 7;
                                    }
                                    return 7;
                                }
                                return 7;
                            }
                            return 7;
                        }
                        return 5;
                    }
                    return 4;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        String M0;
        String M02;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String M03;
        String M04;
        int i15 = pd9Var.f;
        View view = pd9Var.a;
        ThemeActivity themeActivity = this.e;
        boolean z2 = false;
        boolean z3 = true;
        if (i15 != 1) {
            if (i15 != 2) {
                if (i15 != 4) {
                    if (i15 != 5) {
                        if (i15 != 6) {
                            if (i15 != 7) {
                                if (i15 != 14) {
                                    if (i15 != 17) {
                                        if (i15 != 19) {
                                            if (i15 != 21) {
                                                switch (i15) {
                                                    case 10:
                                                        qt7 qt7Var = (qt7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                qt7Var.b(pf6.M0(2131748955, null), pf6.M0(2131748954, null), 2131232037, themeActivity.getMessagesController().R2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (xtb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = xtb.A0();
                                                        } else {
                                                            M03 = pf6.M0(2131753768, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = xtb.o;
                                                            if (i16 == 1) {
                                                                M04 = pf6.M0(2131753772, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = pf6.M0(2131753771, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = pf6.M0(2131753781, "AutoNightAdaptive");
                                                            }
                                                            M03 = jg4.y(M04, " ", M03);
                                                        }
                                                        qt7Var.b(pf6.M0(2131753769, "AutoNightTheme"), M03, 2131231850, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        mc9 mc9Var = (mc9) view;
                                                        g0 g0Var = (g0) mc9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((v86) mc9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - ol.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((k88) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        r79 r79Var = (r79) view;
                                        if (i == themeActivity.I) {
                                            r79Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            r79Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ze3) view).a();
                                    return;
                                }
                                qqb qqbVar = (qqb) view;
                                qqbVar.w = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    qqbVar.setSubtitle(null);
                                    int i17 = xtb.q6;
                                    qqbVar.g(i17, i17);
                                    String M05 = pf6.M0(2131752523, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    qqbVar.o(2131232074, M05, z2);
                                    return;
                                } else if (i != themeActivity.z0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                qqbVar.g(xtb.J5, xtb.G6);
                                                qqbVar.o(2131232046, pf6.M0(2131744500, null), true);
                                                qqbVar.setSubtitle(pf6.M0(2131744499, null));
                                                qqbVar.s = 64;
                                                qqbVar.w = (byte) 60;
                                                qqbVar.x = 20;
                                                return;
                                            } else if (i == themeActivity.B0) {
                                                qqbVar.g(xtb.J5, xtb.G6);
                                                qqbVar.o(2131232045, pf6.M0(2131744945, null), false);
                                                qqbVar.setSubtitle(pf6.M0(2131744971, null));
                                                qqbVar.s = 64;
                                                qqbVar.w = (byte) 60;
                                                qqbVar.x = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        qqbVar.g(xtb.J5, xtb.G6);
                                        qqbVar.o(2131232022, pf6.M0(2131748609, null), true);
                                        qqbVar.setSubtitle(pf6.M0(2131748608, null));
                                        qqbVar.w = (byte) 60;
                                        qqbVar.s = 64;
                                        qqbVar.x = 20;
                                        return;
                                    }
                                    qqbVar.setSubtitle(null);
                                    int i18 = xtb.q6;
                                    qqbVar.g(i18, i18);
                                    qqbVar.o(2131232105, pf6.M0(2131751669, null), false);
                                    return;
                                } else {
                                    qqbVar.setSubtitle(null);
                                    int i19 = xtb.q6;
                                    qqbVar.g(i19, i19);
                                    qqbVar.o(2131232408, pf6.M0(2131751238, null), true);
                                    return;
                                }
                            }
                            uqb uqbVar = (uqb) view;
                            if (i == themeActivity.Y) {
                                uqbVar.f(pf6.M0(2131753776, "AutoNightLocation"), xtb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                uqbVar.f(pf6.M0(2131751114, "EnableAnimations"), zg7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                uqbVar.f(pf6.M0(2131745347, "SendByEnter"), zg7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    uqbVar.g(pf6.M0(2131746141, "RaiseToListen"), pf6.M0(2131746140, "RaiseToListenInfo"), mka.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            uqbVar.f(pf6.M0(2131747146, null), mka.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                uqbVar.g(pf6.M0(2131745045, null), pf6.M0(2131745044, null), themeActivity.getMessagesController().f5(), true, true);
                                                return;
                                            } else if (i == themeActivity.t0) {
                                                uqbVar.f(pf6.M0(2131753660, "BlurInChat"), mka.f(), true);
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            uqbVar.g(pf6.M0(2131751395, "DirectShare"), pf6.M0(2131751394, "DirectShareInfo"), mka.t0, false, true);
                                            return;
                                        }
                                    }
                                    uqbVar.g(pf6.M0(2131747145, null), pf6.M0(2131747144, "PauseMusicOnRecordInfo"), mka.A0, true, true);
                                    return;
                                } else {
                                    uqbVar.g(pf6.M0(2131747967, "NextMediaTap"), pf6.M0(2131747966, "NextMediaTapInfo"), mka.p0, true, true);
                                    return;
                                }
                            } else {
                                uqbVar.g(pf6.M0(2131746139, "RaiseToSpeak"), pf6.M0(2131746138, "RaiseToSpeakInfo"), mka.n0, true, true);
                                return;
                            }
                        }
                        ((a01) view).setProgress(xtb.q);
                        return;
                    }
                    gj5 gj5Var = (gj5) view;
                    if (i == themeActivity.X) {
                        gj5Var.setText(pf6.M0(2131753773, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        gj5Var.setText(pf6.M0(2131753780, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        gj5Var.setText(pf6.M0(2131753774, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        gj5Var.setText(pf6.M0(2131745698, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            gj5Var.setText(pf6.M0(2131752812, "BuildMyOwnTheme"));
                            return;
                        } else {
                            gj5Var.setText(pf6.M0(2131751968, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        gj5Var.setText(pf6.M0(2131743830, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        gj5Var.setText(pf6.M0(2131752182, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        gj5Var.setText(pf6.M0(2131752813, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.u0) {
                        gj5Var.setText(pf6.M0(2131752179, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.x0) {
                        gj5Var.setText(pf6.M0(2131745366, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.J0) {
                        gj5Var.setText(pf6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.H0) {
                        gj5Var.setText(pf6.M0(2131747479, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.G0) {
                        gj5Var.setText(pf6.M0(2131748403, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                ywb ywbVar = (ywb) view;
                if (i == themeActivity.S) {
                    String M06 = pf6.M0(2131753778, "AutoNightDisabled");
                    if (xtb.o == 0) {
                        z2 = true;
                    }
                    ywbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = pf6.M0(2131753772, "AutoNightScheduled");
                    if (xtb.o == 1) {
                        z2 = true;
                    }
                    ywbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = pf6.M0(2131753781, "AutoNightAdaptive");
                    if (xtb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    ywbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = pf6.M0(2131753771, "AutoNightSystemDefault");
                    if (xtb.o != 3) {
                        z3 = false;
                    }
                    ywbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            grb grbVar = (grb) view;
            grbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                grbVar.setText(pf6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (xtb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                grbVar.setText(ThemeActivity.x0());
                return;
            } else if (i == themeActivity.w0) {
                grbVar.setText(pf6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                grbVar.setText(pf6.M0(2131748608, "LiteModeInfo"));
                return;
            } else {
                grbVar.setFixedSize(12);
                grbVar.setText("");
                return;
            }
        }
        osb osbVar = (osb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (xtb.o != 0 && xtb.J != null) {
                osbVar.c(pf6.M0(2131753769, null), xtb.A0(), false, false);
            } else {
                osbVar.c(pf6.M0(2131753769, null), pf6.M0(2131753768, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = xtb.r;
            int i21 = i20 / 60;
            osbVar.c(pf6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = xtb.s;
            int i23 = i22 / 60;
            osbVar.c(pf6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            osbVar.c(pf6.M0(2131753766, "AutoNightUpdateLocation"), xtb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = zg7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = pf6.M0(2131751557, "Default");
            } else if (i24 == 1) {
                M02 = pf6.M0(2131745002, "FirstName");
            } else {
                M02 = pf6.M0(2131745001, "LastName");
            }
            osbVar.c(pf6.M0(2131745006, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            osbVar.b(pf6.M0(2131749010, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = mka.n1;
            if (i25 == 0) {
                M0 = pf6.M0(2131751323, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = pf6.M0(2131751322, "DistanceUnitsKilometers");
            } else {
                M0 = pf6.M0(2131751321, "DistanceUnitsMiles");
            }
            String M010 = pf6.M0(2131751324, "DistanceUnits");
            boolean z4 = themeActivity.Q0;
            if (themeActivity.F0 < 0) {
                z3 = false;
            }
            osbVar.c(M010, M0, z4, z3);
            themeActivity.Q0 = false;
        } else if (i == themeActivity.M) {
            osbVar.c(pf6.M0(2131745514, null), m1a.a().a, themeActivity.R0, false);
        } else if (i == themeActivity.N) {
            String M011 = pf6.M0(2131748182, null);
            if (mka.q0) {
                i3 = 2131748180;
            } else {
                i3 = 2131748181;
            }
            osbVar.c(M011, pf6.M0(i3, null), themeActivity.P0, false);
            themeActivity.P0 = false;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        nub nubVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        ro5 ro5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                nubVar = new osb(context);
                break;
            case 2:
                nubVar = new grb(context);
                break;
            case 3:
                nubVar = new fia(context, (dn9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                vub.X(textView, xtb.G6, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (pf6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = pf6.a0;
                if (z3) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                int i10 = i3 | 48;
                if (z3) {
                    f = 71.0f;
                } else {
                    f = 21.0f;
                }
                if (!z3) {
                    f2 = 23.0f;
                }
                frameLayout.addView(textView, tye.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                vub.s(imageView, xtb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232782);
                if (!pf6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, tye.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                nubVar = frameLayout;
                break;
            case 5:
                nubVar = new gj5(context);
                break;
            case 6:
                nubVar = new kub(this, context);
                break;
            case 7:
                nubVar = new uqb(context);
                break;
            case 8:
                nubVar = new oub(themeActivity, context);
                break;
            case 9:
                frameLayout = new lub(context, (byte) 0);
                frameLayout.b = new ec2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(ol.M(21.0f), ol.M(10.0f), ol.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    ec2[] ec2VarArr = (ec2[]) frameLayout.b;
                    if (i11 < ec2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ec2 ec2Var = new ec2(context, (byte) 0);
                        ec2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ec2Var.e = textPaint;
                        ec2Var.setWillNotDraw(false);
                        ec2Var.c = z;
                        if (z) {
                            i4 = 2131752180;
                        } else {
                            i4 = 2131752181;
                        }
                        ec2Var.setContentDescription(pf6.M0(i4, null));
                        textPaint.setTextSize(ol.M(13.0f));
                        dc2 dc2Var = new dc2(ec2Var, context);
                        ec2Var.d = dc2Var;
                        dc2Var.setSize(ol.M(20.0f));
                        ec2Var.addView(dc2Var, tye.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = mka.k1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        dc2Var.a(z2, false);
                        ec2VarArr[i11] = ec2Var;
                        ec2 ec2Var2 = ((ec2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(ec2Var2, tye.m(0.5f, -1, -1, i5, 0, 0));
                        ((ec2[]) frameLayout.b)[i11].setOnClickListener(new v6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        nubVar = frameLayout;
                        break;
                    }
                }
            case 10:
                nubVar = new qt7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                mub mubVar = new mub(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = mubVar;
                mubVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new bd9(-1, ol.M(148.0f)));
                nubVar = view;
                break;
            case 12:
                final nub nubVar2 = new nub(context, null, (byte) 0);
                nubVar2.setFocusable(false);
                nubVar2.setItemAnimator(null);
                nubVar2.setLayoutAnimation(null);
                nubVar2.setPadding(ol.M(11.0f), 0, ol.M(11.0f), 0);
                nubVar2.setClipToPadding(false);
                v86 v86Var = new v86();
                v86Var.i1(0);
                nubVar2.setLayoutManager(v86Var);
                final g0 g0Var = new g0(themeActivity, context);
                nubVar2.setAdapter(g0Var);
                nubVar2.setOnItemClickListener(new ac9() {
                    @Override
                    public final void c(int i12, View view2) {
                        wtb B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = xtb.J;
                        } else {
                            B0 = xtb.B0();
                        }
                        wtb wtbVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new nwb(wtbVar, false, 1, false, z8));
                        } else {
                            vtb vtbVar = (vtb) g0Var2.e.get(i12);
                            int i13 = wtbVar.Z;
                            int i14 = vtbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                xtb.I1(wtbVar, z7, i14, view2);
                                h14.q(wtbVar, vtbVar.a);
                                xtb.K1(themeActivity2);
                            } else {
                                if (i14 >= 100) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (b == 1) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                themeActivity2.presentFragment(new nwb(wtbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = ol.M(52.0f);
                        int i15 = left - M;
                        nub nubVar3 = nubVar2;
                        if (i15 < 0) {
                            nubVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > nubVar3.getMeasuredWidth()) {
                                nubVar3.A0(i16 - nubVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = nubVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = nubVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                nubVar2.setOnItemLongClickListener((cc9) new k2a(this, g0Var, (byte) 11));
                nubVar2.setLayoutParams(new bd9(-1, ol.M(62.0f)));
                nubVar = nubVar2;
                break;
            case 13:
                nubVar = new iub(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                nubVar = new qqb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                nubVar = new hmb(context, i6);
                break;
            case 16:
                ro5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View v88Var = new v88(context, ro5Var, 0);
                v88Var.setImportantForAccessibility(4);
                nubVar = v88Var;
                break;
            case 17:
                View ze3Var = new ze3(context, themeActivity, themeActivity.f);
                ze3Var.setFocusable(false);
                ze3Var.setLayoutParams(new bd9(-1, -2));
                nubVar = ze3Var;
                break;
            case 19:
                nubVar = new r79(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? mc9Var = new mc9(context, null);
                mc9Var.f3 = new ArrayList();
                mc9Var.h3 = i7;
                mc9Var.setPadding(0, ol.M(12.0f), 0, ol.M(12.0f));
                mc9Var.setFocusable(false);
                mc9Var.setItemAnimator(null);
                mc9Var.setLayoutAnimation(null);
                v86 v86Var2 = new v86(0, false);
                mc9Var.g3 = v86Var2;
                mc9Var.setLayoutManager(v86Var2);
                mc9Var.setAdapter(new vr(mc9Var, (byte) 0));
                mc9Var.i(new wr(mc9Var, (byte) 0));
                mc9Var.setOnItemClickListener(new ur((Object) mc9Var, themeActivity, context, (byte) 0));
                mc9Var.G1();
                nubVar = mc9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                nubVar = new k88(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new pd9(nubVar);
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean z;
        if (pd9Var.f == 4) {
            ywb ywbVar = (ywb) pd9Var.a;
            if (pd9Var.b() == xtb.o) {
                z = true;
            } else {
                z = false;
            }
            ywbVar.setTypeChecked(z);
        }
    }
}
