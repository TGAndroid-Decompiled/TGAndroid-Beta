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
public final class f0 extends tn9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.R0;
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
        if (i != themeActivity.e0 && i != themeActivity.O && i != themeActivity.f0 && i != themeActivity.c0 && i != themeActivity.T && i != themeActivity.U && i != themeActivity.Q && i != themeActivity.P) {
            if (i != themeActivity.j0 && i != themeActivity.d0 && i != themeActivity.C0 && i != themeActivity.I0 && i != themeActivity.O0) {
                if (i != themeActivity.z0 && i != themeActivity.Z && i != themeActivity.g0 && i != themeActivity.S && i != themeActivity.l0 && i != themeActivity.v0 && i != themeActivity.s0 && i != themeActivity.N && i != themeActivity.Q0 && i != themeActivity.G0 && i != themeActivity.J0 && i != themeActivity.K0 && i != themeActivity.L0) {
                    if (i != themeActivity.V && i != themeActivity.W && i != themeActivity.X && i != themeActivity.Y) {
                        if (i != themeActivity.a0 && i != themeActivity.h0 && i != themeActivity.k0 && i != themeActivity.y && i != themeActivity.q0 && i != themeActivity.x && i != themeActivity.t0 && i != themeActivity.r0 && i != themeActivity.A0 && i != themeActivity.D0 && i != themeActivity.P0 && i != themeActivity.M0 && i != themeActivity.N0 && i != themeActivity.m0) {
                            if (i == themeActivity.i0) {
                                return 6;
                            }
                            if (i != themeActivity.b0 && i != themeActivity.K && i != themeActivity.I) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.H) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.J) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.u0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.w0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.y0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.F0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.H0) {
                                                                                    if (i == themeActivity.B0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.E0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.x0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.L && i != themeActivity.M) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
                                                                                            }
                                                                                            if (i == themeActivity.n0) {
                                                                                                return 22;
                                                                                            }
                                                                                            if (i == themeActivity.o0) {
                                                                                                return 23;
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
    public final void t(vo9 vo9Var, int i) {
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
        int i15;
        String M03;
        String M04;
        int i16 = vo9Var.f;
        View view = vo9Var.a;
        ThemeActivity themeActivity = this.e;
        boolean z2 = false;
        boolean z3 = true;
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 4) {
                    if (i16 != 5) {
                        if (i16 != 6) {
                            if (i16 != 7) {
                                if (i16 != 14) {
                                    if (i16 != 17) {
                                        if (i16 != 19) {
                                            if (i16 != 21) {
                                                if (i16 != 23) {
                                                    switch (i16) {
                                                        case 10:
                                                            g48 g48Var = (g48) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    g48Var.b(uo6.M0(2131748851, null), uo6.M0(2131748850, null), 2131232044, themeActivity.getMessagesController().W2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (d7c.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = d7c.A0();
                                                            } else {
                                                                M03 = uo6.M0(2131753737, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = d7c.o;
                                                                if (i17 == 1) {
                                                                    M04 = uo6.M0(2131753741, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = uo6.M0(2131753740, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = uo6.M0(2131753750, "AutoNightAdaptive");
                                                                }
                                                                M03 = jz6.n(M04, " ", M03);
                                                            }
                                                            g48Var.b(uo6.M0(2131753738, "AutoNightTheme"), M03, 2131231856, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.J1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            un9 un9Var = (un9) view;
                                                            g0 g0Var = (g0) un9Var.getAdapter();
                                                            g0Var.f();
                                                            int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = g0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((bi6) un9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - cn.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                u7c u7cVar = (u7c) view;
                                                if (themeActivity.p0 == 1) {
                                                    i13 = 2131748106;
                                                } else {
                                                    i13 = 2131748108;
                                                }
                                                u7cVar.d(uo6.M0(i13, null), false);
                                                return;
                                            }
                                            ((fj8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        bj9 bj9Var = (bj9) view;
                                        if (i == themeActivity.L) {
                                            bj9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            bj9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((wi3) view).a();
                                    return;
                                }
                                w3c w3cVar = (w3c) view;
                                w3cVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    w3cVar.setSubtitle(null);
                                    int i18 = d7c.k6;
                                    w3cVar.g(i18, i18);
                                    String M05 = uo6.M0(2131752493, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    w3cVar.o(2131232081, M05, z2);
                                    return;
                                } else if (i != themeActivity.F0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                w3cVar.g(d7c.D5, d7c.A6);
                                                w3cVar.o(2131232053, uo6.M0(2131744310, null), true);
                                                w3cVar.setSubtitle(uo6.M0(2131744309, null));
                                                w3cVar.s = 64;
                                                w3cVar.x = (byte) 60;
                                                w3cVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.H0) {
                                                w3cVar.g(d7c.D5, d7c.A6);
                                                w3cVar.o(2131232052, uo6.M0(2131744757, null), false);
                                                w3cVar.setSubtitle(uo6.M0(2131744783, null));
                                                w3cVar.s = 64;
                                                w3cVar.x = (byte) 60;
                                                w3cVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        w3cVar.g(d7c.D5, d7c.A6);
                                        w3cVar.o(2131232029, uo6.M0(2131748505, null), true);
                                        w3cVar.setSubtitle(uo6.M0(2131748504, null));
                                        w3cVar.x = (byte) 60;
                                        w3cVar.s = 64;
                                        w3cVar.y = 20;
                                        return;
                                    }
                                    w3cVar.setSubtitle(null);
                                    int i19 = d7c.k6;
                                    w3cVar.g(i19, i19);
                                    w3cVar.o(2131232112, uo6.M0(2131751635, null), false);
                                    return;
                                } else {
                                    w3cVar.setSubtitle(null);
                                    int i20 = d7c.k6;
                                    w3cVar.g(i20, i20);
                                    w3cVar.o(2131232415, uo6.M0(2131751204, null), true);
                                    return;
                                }
                            }
                            a4c a4cVar = (a4c) view;
                            if (i == themeActivity.b0) {
                                a4cVar.f(uo6.M0(2131753745, "AutoNightLocation"), d7c.p, true);
                                return;
                            } else if (i == themeActivity.R) {
                                a4cVar.f(uo6.M0(2131751080, "EnableAnimations"), cq7.g1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.K) {
                                a4cVar.f(uo6.M0(2131745188, "SendByEnter"), cq7.g1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.I) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    a4cVar.g(uo6.M0(2131745991, "RaiseToListen"), uo6.M0(2131745990, "RaiseToListenInfo"), xwa.n0, true, true);
                                    return;
                                } else if (i != themeActivity.J) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            a4cVar.f(uo6.M0(2131746997, null), xwa.A0, true);
                                            return;
                                        } else if (i != themeActivity.H) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                a4cVar.g(uo6.M0(2131744886, null), uo6.M0(2131744885, null), themeActivity.getMessagesController().m5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            a4cVar.g(uo6.M0(2131751361, "DirectShare"), uo6.M0(2131751360, "DirectShareInfo"), xwa.s0, false, true);
                                            return;
                                        }
                                    }
                                    a4cVar.g(uo6.M0(2131746996, null), uo6.M0(2131746995, "PauseMusicOnRecordInfo"), xwa.z0, true, true);
                                    return;
                                } else {
                                    a4cVar.g(uo6.M0(2131747818, "NextMediaTap"), uo6.M0(2131747817, "NextMediaTapInfo"), xwa.o0, true, true);
                                    return;
                                }
                            } else {
                                a4cVar.g(uo6.M0(2131745989, "RaiseToSpeak"), uo6.M0(2131745988, "RaiseToSpeakInfo"), xwa.m0, true, true);
                                return;
                            }
                        }
                        ((z11) view).setProgress(d7c.q);
                        return;
                    }
                    tr5 tr5Var = (tr5) view;
                    if (i == themeActivity.a0) {
                        tr5Var.setText(uo6.M0(2131753742, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.h0) {
                        tr5Var.setText(uo6.M0(2131753749, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.k0) {
                        tr5Var.setText(uo6.M0(2131753743, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        tr5Var.setText(uo6.M0(2131745545, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.q0) {
                        if (themeActivity.f == 3) {
                            tr5Var.setText(uo6.M0(2131752782, "BuildMyOwnTheme"));
                            return;
                        } else {
                            tr5Var.setText(uo6.M0(2131751934, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        tr5Var.setText(uo6.M0(2131743640, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.t0) {
                        tr5Var.setText(uo6.M0(2131752149, "ChatList"));
                        return;
                    } else if (i == themeActivity.r0) {
                        tr5Var.setText(uo6.M0(2131752783, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.A0) {
                        tr5Var.setText(uo6.M0(2131752146, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.D0) {
                        tr5Var.setText(uo6.M0(2131745207, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.P0) {
                        tr5Var.setText(uo6.M0(2131754193, null));
                        return;
                    } else if (i == themeActivity.N0) {
                        tr5Var.setText(uo6.M0(2131747330, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.M0) {
                        tr5Var.setText(uo6.M0(2131748299, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.m0) {
                        tr5Var.setText(uo6.M0(2131748110, null));
                        return;
                    } else {
                        return;
                    }
                }
                kac kacVar = (kac) view;
                if (i == themeActivity.V) {
                    String M06 = uo6.M0(2131753747, "AutoNightDisabled");
                    if (d7c.o == 0) {
                        z2 = true;
                    }
                    kacVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.W) {
                    String M07 = uo6.M0(2131753741, "AutoNightScheduled");
                    if (d7c.o == 1) {
                        z2 = true;
                    }
                    kacVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.X) {
                    String M08 = uo6.M0(2131753750, "AutoNightAdaptive");
                    if (d7c.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.Y != -1) {
                        z2 = true;
                    }
                    kacVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.Y) {
                    String M09 = uo6.M0(2131753740, "AutoNightSystemDefault");
                    if (d7c.o != 3) {
                        z3 = false;
                    }
                    kacVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            m4c m4cVar = (m4c) view;
            m4cVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                m4cVar.setText(uo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (d7c.q * 100.0f))));
                return;
            } else if (i == themeActivity.d0) {
                m4cVar.setText(ThemeActivity.F0());
                return;
            } else if (i == themeActivity.C0) {
                m4cVar.setText(uo6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                m4cVar.setText(uo6.M0(2131748504, "LiteModeInfo"));
                return;
            } else {
                m4cVar.setFixedSize(12);
                m4cVar.setText("");
                return;
            }
        }
        u5c u5cVar = (u5c) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (d7c.o != 0 && d7c.J != null) {
                u5cVar.c(uo6.M0(2131753738, null), d7c.A0(), false, false);
            } else {
                u5cVar.c(uo6.M0(2131753738, null), uo6.M0(2131753737, null), false, false);
            }
        } else if (i == themeActivity.e0) {
            int i21 = d7c.r;
            int i22 = i21 / 60;
            u5cVar.c(uo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i22), Integer.valueOf(i21 - (i22 * 60))), false, true);
        } else if (i == themeActivity.f0) {
            int i23 = d7c.s;
            int i24 = i23 / 60;
            u5cVar.c(uo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i24), Integer.valueOf(i23 - (i24 * 60))), false, false);
        } else if (i == themeActivity.c0) {
            u5cVar.c(uo6.M0(2131753735, "AutoNightUpdateLocation"), d7c.w, false, false);
        } else if (i == themeActivity.U) {
            int i25 = cq7.g1().getInt("sortContactsBy", 0);
            if (i25 == 0) {
                M02 = uo6.M0(2131751523, "Default");
            } else if (i25 == 1) {
                M02 = uo6.M0(2131744814, "FirstName");
            } else {
                M02 = uo6.M0(2131744813, "LastName");
            }
            u5cVar.c(uo6.M0(2131744818, "SortBy"), M02, false, true);
        } else if (i == themeActivity.T) {
            u5cVar.b(uo6.M0(2131748906, "ImportContacts"), true);
        } else if (i == themeActivity.O) {
            int i26 = xwa.o1;
            if (i26 == 0) {
                M0 = uo6.M0(2131751289, "DistanceUnitsAutomatic");
            } else if (i26 == 1) {
                M0 = uo6.M0(2131751288, "DistanceUnitsKilometers");
            } else {
                M0 = uo6.M0(2131751287, "DistanceUnitsMiles");
            }
            String M010 = uo6.M0(2131751290, "DistanceUnits");
            boolean z4 = themeActivity.W0;
            if (themeActivity.L0 < 0) {
                z3 = false;
            }
            u5cVar.c(M010, M0, z4, z3);
            themeActivity.W0 = false;
        } else if (i == themeActivity.P) {
            u5cVar.c(uo6.M0(2131745361, null), hda.a().a, themeActivity.X0, false);
        } else if (i == themeActivity.Q) {
            String M011 = uo6.M0(2131748073, null);
            if (xwa.p0) {
                i3 = 2131748071;
            } else {
                i3 = 2131748072;
            }
            u5cVar.c(M011, uo6.M0(i3, null), themeActivity.V0, false);
            themeActivity.V0 = false;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        dk7 dk7Var;
        int i6;
        dx5 dx5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                dk7Var = new u5c(context);
                break;
            case 2:
                dk7Var = new m4c(context);
                break;
            case 3:
                dk7Var = new qua(context, (hd9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                f8c.X(textView, d7c.A6, null);
                k09.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (uo6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = uo6.a0;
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
                frameLayout.addView(textView, eff.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                f8c.s(imageView, d7c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232794);
                if (!uo6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, eff.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                dk7Var = frameLayout;
                break;
            case 5:
                dk7Var = new tr5(context);
                break;
            case 6:
                dk7Var = new q7c(this, context);
                break;
            case 7:
                dk7Var = new a4c(context);
                break;
            case 8:
                dk7Var = new y7c(themeActivity, context);
                break;
            case 9:
                frameLayout = new r7c(context, (byte) 0);
                frameLayout.b = new ue2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(cn.M(21.0f), cn.M(10.0f), cn.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    ue2[] ue2VarArr = (ue2[]) frameLayout.b;
                    if (i11 >= ue2VarArr.length) {
                        dk7Var = frameLayout;
                        break;
                    } else {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ue2 ue2Var = new ue2(context, (byte) 0);
                        ue2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ue2Var.e = textPaint;
                        ue2Var.setWillNotDraw(false);
                        ue2Var.c = z;
                        if (z) {
                            i4 = 2131752147;
                        } else {
                            i4 = 2131752148;
                        }
                        ue2Var.setContentDescription(uo6.M0(i4, null));
                        textPaint.setTextSize(cn.M(13.0f));
                        te2 te2Var = new te2(ue2Var, context);
                        ue2Var.d = te2Var;
                        te2Var.setSize(cn.M(20.0f));
                        ue2Var.addView(te2Var, eff.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = xwa.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        te2Var.a(z2, false);
                        ue2VarArr[i11] = ue2Var;
                        ue2 ue2Var2 = ((ue2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(ue2Var2, eff.m(0.5f, -1, -1, i5, 0, 0));
                        ((ue2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    }
                }
            case 10:
                dk7Var = new g48(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                s7c s7cVar = new s7c(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = s7cVar;
                s7cVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new ho9(-1, cn.M(148.0f)));
                dk7Var = view;
                break;
            case 12:
                final t7c t7cVar = new t7c(context, null, (byte) 0);
                t7cVar.setFocusable(false);
                t7cVar.setItemAnimator(null);
                t7cVar.setLayoutAnimation(null);
                t7cVar.setPadding(cn.M(11.0f), 0, cn.M(11.0f), 0);
                t7cVar.setClipToPadding(false);
                bi6 bi6Var = new bi6();
                bi6Var.i1(0);
                t7cVar.setLayoutManager(bi6Var);
                final g0 g0Var = new g0(themeActivity, context);
                t7cVar.setAdapter(g0Var);
                t7cVar.setOnItemClickListener(new in9() {
                    @Override
                    public final void d(int i12, View view2) {
                        c7c B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = d7c.J;
                        } else {
                            B0 = d7c.B0();
                        }
                        c7c c7cVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new y9c(c7cVar, false, 1, false, z8));
                        } else {
                            b7c b7cVar = (b7c) g0Var2.e.get(i12);
                            int i13 = c7cVar.c0;
                            int i14 = b7cVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                d7c.K1(c7cVar, z7, i14, view2);
                                f64.r(c7cVar, b7cVar.a);
                                d7c.M1(themeActivity2);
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
                                themeActivity2.presentFragment(new y9c(c7cVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = cn.M(52.0f);
                        int i15 = left - M;
                        t7c t7cVar2 = t7cVar;
                        if (i15 < 0) {
                            t7cVar2.C0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > t7cVar2.getMeasuredWidth()) {
                                t7cVar2.C0(i16 - t7cVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = t7cVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = t7cVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                t7cVar.setOnItemLongClickListener((kn9) new l8a(this, g0Var, (byte) 15));
                t7cVar.setLayoutParams(new ho9(-1, cn.M(62.0f)));
                dk7Var = t7cVar;
                break;
            case 13:
                frameLayout = new o7c(themeActivity, context);
                dk7Var = frameLayout;
                break;
            case 14:
            case 18:
            default:
                dk7Var = new w3c(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new ozb(context, i6);
                dk7Var = frameLayout;
                break;
            case 16:
                dx5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                frameLayout = new qj8(context, dx5Var, 0);
                frameLayout.setImportantForAccessibility(4);
                dk7Var = frameLayout;
                break;
            case 17:
                frameLayout = new wi3(context, themeActivity, themeActivity.f);
                frameLayout.setFocusable(false);
                frameLayout.setLayoutParams(new ho9(-1, -2));
                dk7Var = frameLayout;
                break;
            case 19:
                dk7Var = new bj9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new un9(context, null);
                frameLayout.i3 = new ArrayList();
                frameLayout.k3 = i7;
                frameLayout.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                frameLayout.setFocusable(false);
                frameLayout.setItemAnimator(null);
                frameLayout.setLayoutAnimation(null);
                bi6 bi6Var2 = new bi6(0, false);
                frameLayout.j3 = bi6Var2;
                frameLayout.setLayoutManager(bi6Var2);
                frameLayout.setAdapter(new lt(frameLayout, (byte) 0));
                frameLayout.i(new mt(frameLayout, (byte) 0));
                frameLayout.setOnItemClickListener(new kt((Object) frameLayout, themeActivity, context, (byte) 0));
                frameLayout.I1();
                dk7Var = frameLayout;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                dk7Var = new fj8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                dk7 dk7Var2 = new dk7(context);
                dk7Var2.setDelegate(new l8a(this, dk7Var2, (byte) 14));
                dk7Var = dk7Var2;
                break;
            case 23:
                ?? m4cVar = new m4c(context);
                m4cVar.H = -1;
                m4cVar.I = 1.0f;
                dk7Var = m4cVar;
                break;
        }
        return new vo9(dk7Var);
    }

    @Override
    public final void y(vo9 vo9Var) {
        boolean z;
        if (vo9Var.f == 4) {
            kac kacVar = (kac) vo9Var.a;
            if (vo9Var.b() == d7c.o) {
                z = true;
            } else {
                z = false;
            }
            kacVar.setTypeChecked(z);
        }
    }
}
