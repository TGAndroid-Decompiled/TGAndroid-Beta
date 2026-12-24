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
public final class f0 extends to9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
    public final void t(vp9 vp9Var, int i) {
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
        int i16 = vp9Var.f;
        View view = vp9Var.a;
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
                                                            u48 u48Var = (u48) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    u48Var.b(xo6.M0(2131748848, null), xo6.M0(2131748847, null), 2131232044, themeActivity.getMessagesController().V2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (l8c.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = l8c.A0();
                                                            } else {
                                                                M03 = xo6.M0(2131753737, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = l8c.o;
                                                                if (i17 == 1) {
                                                                    M04 = xo6.M0(2131753741, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = xo6.M0(2131753740, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = xo6.M0(2131753750, "AutoNightAdaptive");
                                                                }
                                                                M03 = yz6.m(M04, " ", M03);
                                                            }
                                                            u48Var.b(xo6.M0(2131753738, "AutoNightTheme"), M03, 2131231856, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.I1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            uo9 uo9Var = (uo9) view;
                                                            g0 g0Var = (g0) uo9Var.getAdapter();
                                                            g0Var.f();
                                                            int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = g0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((di6) uo9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - cn.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                c9c c9cVar = (c9c) view;
                                                if (themeActivity.p0 == 1) {
                                                    i13 = 2131748103;
                                                } else {
                                                    i13 = 2131748105;
                                                }
                                                c9cVar.d(xo6.M0(i13, null), false);
                                                return;
                                            }
                                            ((hk8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        bk9 bk9Var = (bk9) view;
                                        if (i == themeActivity.L) {
                                            bk9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            bk9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((yi3) view).a();
                                    return;
                                }
                                c5c c5cVar = (c5c) view;
                                c5cVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    c5cVar.setSubtitle(null);
                                    int i18 = l8c.k6;
                                    c5cVar.g(i18, i18);
                                    String M05 = xo6.M0(2131752493, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    c5cVar.o(2131232081, M05, z2);
                                    return;
                                } else if (i != themeActivity.F0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                c5cVar.g(l8c.D5, l8c.A6);
                                                c5cVar.o(2131232053, xo6.M0(2131744307, null), true);
                                                c5cVar.setSubtitle(xo6.M0(2131744306, null));
                                                c5cVar.s = 64;
                                                c5cVar.x = (byte) 60;
                                                c5cVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.H0) {
                                                c5cVar.g(l8c.D5, l8c.A6);
                                                c5cVar.o(2131232052, xo6.M0(2131744754, null), false);
                                                c5cVar.setSubtitle(xo6.M0(2131744780, null));
                                                c5cVar.s = 64;
                                                c5cVar.x = (byte) 60;
                                                c5cVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        c5cVar.g(l8c.D5, l8c.A6);
                                        c5cVar.o(2131232029, xo6.M0(2131748502, null), true);
                                        c5cVar.setSubtitle(xo6.M0(2131748501, null));
                                        c5cVar.x = (byte) 60;
                                        c5cVar.s = 64;
                                        c5cVar.y = 20;
                                        return;
                                    }
                                    c5cVar.setSubtitle(null);
                                    int i19 = l8c.k6;
                                    c5cVar.g(i19, i19);
                                    c5cVar.o(2131232112, xo6.M0(2131751635, null), false);
                                    return;
                                } else {
                                    c5cVar.setSubtitle(null);
                                    int i20 = l8c.k6;
                                    c5cVar.g(i20, i20);
                                    c5cVar.o(2131232415, xo6.M0(2131751204, null), true);
                                    return;
                                }
                            }
                            g5c g5cVar = (g5c) view;
                            if (i == themeActivity.b0) {
                                g5cVar.f(xo6.M0(2131753745, "AutoNightLocation"), l8c.p, true);
                                return;
                            } else if (i == themeActivity.R) {
                                g5cVar.f(xo6.M0(2131751080, "EnableAnimations"), pq7.f1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.K) {
                                g5cVar.f(xo6.M0(2131745185, "SendByEnter"), pq7.f1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.I) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    g5cVar.g(xo6.M0(2131745988, "RaiseToListen"), xo6.M0(2131745987, "RaiseToListenInfo"), yxa.n0, true, true);
                                    return;
                                } else if (i != themeActivity.J) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            g5cVar.f(xo6.M0(2131746994, null), yxa.A0, true);
                                            return;
                                        } else if (i != themeActivity.H) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                g5cVar.g(xo6.M0(2131744883, null), xo6.M0(2131744882, null), themeActivity.getMessagesController().l5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            g5cVar.g(xo6.M0(2131751361, "DirectShare"), xo6.M0(2131751360, "DirectShareInfo"), yxa.s0, false, true);
                                            return;
                                        }
                                    }
                                    g5cVar.g(xo6.M0(2131746993, null), xo6.M0(2131746992, "PauseMusicOnRecordInfo"), yxa.z0, true, true);
                                    return;
                                } else {
                                    g5cVar.g(xo6.M0(2131747815, "NextMediaTap"), xo6.M0(2131747814, "NextMediaTapInfo"), yxa.o0, true, true);
                                    return;
                                }
                            } else {
                                g5cVar.g(xo6.M0(2131745986, "RaiseToSpeak"), xo6.M0(2131745985, "RaiseToSpeakInfo"), yxa.m0, true, true);
                                return;
                            }
                        }
                        ((b21) view).setProgress(l8c.q);
                        return;
                    }
                    xr5 xr5Var = (xr5) view;
                    if (i == themeActivity.a0) {
                        xr5Var.setText(xo6.M0(2131753742, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.h0) {
                        xr5Var.setText(xo6.M0(2131753749, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.k0) {
                        xr5Var.setText(xo6.M0(2131753743, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        xr5Var.setText(xo6.M0(2131745542, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.q0) {
                        if (themeActivity.f == 3) {
                            xr5Var.setText(xo6.M0(2131752782, "BuildMyOwnTheme"));
                            return;
                        } else {
                            xr5Var.setText(xo6.M0(2131751934, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        xr5Var.setText(xo6.M0(2131743637, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.t0) {
                        xr5Var.setText(xo6.M0(2131752149, "ChatList"));
                        return;
                    } else if (i == themeActivity.r0) {
                        xr5Var.setText(xo6.M0(2131752783, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.A0) {
                        xr5Var.setText(xo6.M0(2131752146, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.D0) {
                        xr5Var.setText(xo6.M0(2131745204, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.P0) {
                        xr5Var.setText(xo6.M0(2131754193, null));
                        return;
                    } else if (i == themeActivity.N0) {
                        xr5Var.setText(xo6.M0(2131747327, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.M0) {
                        xr5Var.setText(xo6.M0(2131748296, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.m0) {
                        xr5Var.setText(xo6.M0(2131748107, null));
                        return;
                    } else {
                        return;
                    }
                }
                tbc tbcVar = (tbc) view;
                if (i == themeActivity.V) {
                    String M06 = xo6.M0(2131753747, "AutoNightDisabled");
                    if (l8c.o == 0) {
                        z2 = true;
                    }
                    tbcVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.W) {
                    String M07 = xo6.M0(2131753741, "AutoNightScheduled");
                    if (l8c.o == 1) {
                        z2 = true;
                    }
                    tbcVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.X) {
                    String M08 = xo6.M0(2131753750, "AutoNightAdaptive");
                    if (l8c.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.Y != -1) {
                        z2 = true;
                    }
                    tbcVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.Y) {
                    String M09 = xo6.M0(2131753740, "AutoNightSystemDefault");
                    if (l8c.o != 3) {
                        z3 = false;
                    }
                    tbcVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            s5c s5cVar = (s5c) view;
            s5cVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                s5cVar.setText(xo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (l8c.q * 100.0f))));
                return;
            } else if (i == themeActivity.d0) {
                s5cVar.setText(ThemeActivity.F0());
                return;
            } else if (i == themeActivity.C0) {
                s5cVar.setText(xo6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                s5cVar.setText(xo6.M0(2131748501, "LiteModeInfo"));
                return;
            } else {
                s5cVar.setFixedSize(12);
                s5cVar.setText("");
                return;
            }
        }
        b7c b7cVar = (b7c) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (l8c.o != 0 && l8c.J != null) {
                b7cVar.c(xo6.M0(2131753738, null), l8c.A0(), false, false);
            } else {
                b7cVar.c(xo6.M0(2131753738, null), xo6.M0(2131753737, null), false, false);
            }
        } else if (i == themeActivity.e0) {
            int i21 = l8c.r;
            int i22 = i21 / 60;
            b7cVar.c(xo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i22), Integer.valueOf(i21 - (i22 * 60))), false, true);
        } else if (i == themeActivity.f0) {
            int i23 = l8c.s;
            int i24 = i23 / 60;
            b7cVar.c(xo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i24), Integer.valueOf(i23 - (i24 * 60))), false, false);
        } else if (i == themeActivity.c0) {
            b7cVar.c(xo6.M0(2131753735, "AutoNightUpdateLocation"), l8c.w, false, false);
        } else if (i == themeActivity.U) {
            int i25 = pq7.f1().getInt("sortContactsBy", 0);
            if (i25 == 0) {
                M02 = xo6.M0(2131751523, "Default");
            } else if (i25 == 1) {
                M02 = xo6.M0(2131744811, "FirstName");
            } else {
                M02 = xo6.M0(2131744810, "LastName");
            }
            b7cVar.c(xo6.M0(2131744815, "SortBy"), M02, false, true);
        } else if (i == themeActivity.T) {
            b7cVar.b(xo6.M0(2131748903, "ImportContacts"), true);
        } else if (i == themeActivity.O) {
            int i26 = yxa.o1;
            if (i26 == 0) {
                M0 = xo6.M0(2131751289, "DistanceUnitsAutomatic");
            } else if (i26 == 1) {
                M0 = xo6.M0(2131751288, "DistanceUnitsKilometers");
            } else {
                M0 = xo6.M0(2131751287, "DistanceUnitsMiles");
            }
            String M010 = xo6.M0(2131751290, "DistanceUnits");
            boolean z4 = themeActivity.W0;
            if (themeActivity.L0 < 0) {
                z3 = false;
            }
            b7cVar.c(M010, M0, z4, z3);
            themeActivity.W0 = false;
        } else if (i == themeActivity.P) {
            b7cVar.c(xo6.M0(2131745358, null), hea.a().a, themeActivity.X0, false);
        } else if (i == themeActivity.Q) {
            String M011 = xo6.M0(2131748070, null);
            if (yxa.p0) {
                i3 = 2131748068;
            } else {
                i3 = 2131748069;
            }
            b7cVar.c(M011, xo6.M0(i3, null), themeActivity.V0, false);
            themeActivity.V0 = false;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        sk7 sk7Var;
        int i6;
        hx5 hx5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                sk7Var = new b7c(context);
                break;
            case 2:
                sk7Var = new s5c(context);
                break;
            case 3:
                sk7Var = new qva(context, (dg9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                n9c.X(textView, l8c.A6, null);
                j19.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (xo6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = xo6.a0;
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
                frameLayout.addView(textView, mgf.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                n9c.s(imageView, l8c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232794);
                if (!xo6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, mgf.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                sk7Var = frameLayout;
                break;
            case 5:
                sk7Var = new xr5(context);
                break;
            case 6:
                sk7Var = new y8c(this, context);
                break;
            case 7:
                sk7Var = new g5c(context);
                break;
            case 8:
                sk7Var = new g9c(themeActivity, context);
                break;
            case 9:
                frameLayout = new z8c(context, (byte) 0);
                frameLayout.b = new ve2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(cn.M(21.0f), cn.M(10.0f), cn.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    ve2[] ve2VarArr = (ve2[]) frameLayout.b;
                    if (i11 >= ve2VarArr.length) {
                        sk7Var = frameLayout;
                        break;
                    } else {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ve2 ve2Var = new ve2(context, (byte) 0);
                        ve2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ve2Var.e = textPaint;
                        ve2Var.setWillNotDraw(false);
                        ve2Var.c = z;
                        if (z) {
                            i4 = 2131752147;
                        } else {
                            i4 = 2131752148;
                        }
                        ve2Var.setContentDescription(xo6.M0(i4, null));
                        textPaint.setTextSize(cn.M(13.0f));
                        ue2 ue2Var = new ue2(ve2Var, context);
                        ve2Var.d = ue2Var;
                        ue2Var.setSize(cn.M(20.0f));
                        ve2Var.addView(ue2Var, mgf.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = yxa.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ue2Var.a(z2, false);
                        ve2VarArr[i11] = ve2Var;
                        ve2 ve2Var2 = ((ve2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(ve2Var2, mgf.m(0.5f, -1, -1, i5, 0, 0));
                        ((ve2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    }
                }
            case 10:
                sk7Var = new u48(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                a9c a9cVar = new a9c(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = a9cVar;
                a9cVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new hp9(-1, cn.M(148.0f)));
                sk7Var = view;
                break;
            case 12:
                final b9c b9cVar = new b9c(context, null, (byte) 0);
                b9cVar.setFocusable(false);
                b9cVar.setItemAnimator(null);
                b9cVar.setLayoutAnimation(null);
                b9cVar.setPadding(cn.M(11.0f), 0, cn.M(11.0f), 0);
                b9cVar.setClipToPadding(false);
                di6 di6Var = new di6();
                di6Var.i1(0);
                b9cVar.setLayoutManager(di6Var);
                final g0 g0Var = new g0(themeActivity, context);
                b9cVar.setAdapter(g0Var);
                b9cVar.setOnItemClickListener(new io9() {
                    @Override
                    public final void d(int i12, View view2) {
                        k8c B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = l8c.J;
                        } else {
                            B0 = l8c.B0();
                        }
                        k8c k8cVar = B0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new hbc(k8cVar, false, 1, false, z8));
                        } else {
                            j8c j8cVar = (j8c) g0Var2.e.get(i12);
                            int i13 = k8cVar.c0;
                            int i14 = j8cVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                l8c.K1(k8cVar, z7, i14, view2);
                                h64.r(k8cVar, j8cVar.a);
                                l8c.M1(themeActivity2);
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
                                themeActivity2.presentFragment(new hbc(k8cVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = cn.M(52.0f);
                        int i15 = left - M;
                        b9c b9cVar2 = b9cVar;
                        if (i15 < 0) {
                            b9cVar2.C0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > b9cVar2.getMeasuredWidth()) {
                                b9cVar2.C0(i16 - b9cVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = b9cVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = b9cVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                b9cVar.setOnItemLongClickListener((ko9) new l9a(this, g0Var, (byte) 15));
                b9cVar.setLayoutParams(new hp9(-1, cn.M(62.0f)));
                sk7Var = b9cVar;
                break;
            case 13:
                frameLayout = new w8c(themeActivity, context);
                sk7Var = frameLayout;
                break;
            case 14:
            case 18:
            default:
                sk7Var = new c5c(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new v0c(context, i6);
                sk7Var = frameLayout;
                break;
            case 16:
                hx5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                frameLayout = new rk8(context, hx5Var, 0);
                frameLayout.setImportantForAccessibility(4);
                sk7Var = frameLayout;
                break;
            case 17:
                frameLayout = new yi3(context, themeActivity, themeActivity.f);
                frameLayout.setFocusable(false);
                frameLayout.setLayoutParams(new hp9(-1, -2));
                sk7Var = frameLayout;
                break;
            case 19:
                sk7Var = new bk9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new uo9(context, null);
                frameLayout.i3 = new ArrayList();
                frameLayout.k3 = i7;
                frameLayout.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                frameLayout.setFocusable(false);
                frameLayout.setItemAnimator(null);
                frameLayout.setLayoutAnimation(null);
                di6 di6Var2 = new di6(0, false);
                frameLayout.j3 = di6Var2;
                frameLayout.setLayoutManager(di6Var2);
                frameLayout.setAdapter(new lt(frameLayout, (byte) 0));
                frameLayout.i(new mt(frameLayout, (byte) 0));
                frameLayout.setOnItemClickListener(new kt((Object) frameLayout, themeActivity, context, (byte) 0));
                frameLayout.H1();
                sk7Var = frameLayout;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                sk7Var = new hk8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                sk7 sk7Var2 = new sk7(context);
                sk7Var2.setDelegate(new l9a(this, sk7Var2, (byte) 14));
                sk7Var = sk7Var2;
                break;
            case 23:
                ?? s5cVar = new s5c(context);
                s5cVar.H = -1;
                s5cVar.I = 1.0f;
                sk7Var = s5cVar;
                break;
        }
        return new vp9(sk7Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
        boolean z;
        if (vp9Var.f == 4) {
            tbc tbcVar = (tbc) vp9Var.a;
            if (vp9Var.b() == l8c.o) {
                z = true;
            } else {
                z = false;
            }
            tbcVar.setTypeChecked(z);
        }
    }
}
