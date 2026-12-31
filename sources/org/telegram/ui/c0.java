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
public final class c0 extends qb9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public c0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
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
    public final void t(rc9 rc9Var, int i) {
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
        int i16 = rc9Var.f;
        View view = rc9Var.a;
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
                                                            iu7 iu7Var = (iu7) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    iu7Var.b(rf6.M0(2131748851, null), rf6.M0(2131748850, null), 2131232044, themeActivity.getMessagesController().U2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (ave.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = ave.A0();
                                                            } else {
                                                                M03 = rf6.M0(2131753737, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = ave.o;
                                                                if (i17 == 1) {
                                                                    M04 = rf6.M0(2131753741, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = rf6.M0(2131753740, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = rf6.M0(2131753750, "AutoNightAdaptive");
                                                                }
                                                                M03 = zo6.o(M04, " ", M03);
                                                            }
                                                            iu7Var.b(rf6.M0(2131753738, "AutoNightTheme"), M03, 2131231856, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.J1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            rb9 rb9Var = (rb9) view;
                                                            d0 d0Var = (d0) rb9Var.getAdapter();
                                                            d0Var.f();
                                                            int indexOf = d0Var.e.indexOf(d0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = d0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((l86) rb9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - pm.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                qve qveVar = (qve) view;
                                                if (themeActivity.p0 == 1) {
                                                    i13 = 2131748073;
                                                } else {
                                                    i13 = 2131748075;
                                                }
                                                qveVar.d(rf6.M0(i13, null), false);
                                                return;
                                            }
                                            ((b98) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        g79 g79Var = (g79) view;
                                        if (i == themeActivity.L) {
                                            g79Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            g79Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((ee3) view).a();
                                    return;
                                }
                                rre rreVar = (rre) view;
                                rreVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    rreVar.setSubtitle(null);
                                    int i18 = ave.k6;
                                    rreVar.g(i18, i18);
                                    String M05 = rf6.M0(2131752493, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    rreVar.o(2131232081, M05, z2);
                                    return;
                                } else if (i != themeActivity.F0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                rreVar.g(ave.D5, ave.A6);
                                                rreVar.o(2131232053, rf6.M0(2131744275, null), true);
                                                rreVar.setSubtitle(rf6.M0(2131744274, null));
                                                rreVar.s = 64;
                                                rreVar.x = (byte) 60;
                                                rreVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.H0) {
                                                rreVar.g(ave.D5, ave.A6);
                                                rreVar.o(2131232052, rf6.M0(2131744722, null), false);
                                                rreVar.setSubtitle(rf6.M0(2131744748, null));
                                                rreVar.s = 64;
                                                rreVar.x = (byte) 60;
                                                rreVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        rreVar.g(ave.D5, ave.A6);
                                        rreVar.o(2131232029, rf6.M0(2131748502, null), true);
                                        rreVar.setSubtitle(rf6.M0(2131748501, null));
                                        rreVar.x = (byte) 60;
                                        rreVar.s = 64;
                                        rreVar.y = 20;
                                        return;
                                    }
                                    rreVar.setSubtitle(null);
                                    int i19 = ave.k6;
                                    rreVar.g(i19, i19);
                                    rreVar.o(2131232112, rf6.M0(2131751635, null), false);
                                    return;
                                } else {
                                    rreVar.setSubtitle(null);
                                    int i20 = ave.k6;
                                    rreVar.g(i20, i20);
                                    rreVar.o(2131232415, rf6.M0(2131751204, null), true);
                                    return;
                                }
                            }
                            vre vreVar = (vre) view;
                            if (i == themeActivity.b0) {
                                vreVar.f(rf6.M0(2131753745, "AutoNightLocation"), ave.p, true);
                                return;
                            } else if (i == themeActivity.R) {
                                vreVar.f(rf6.M0(2131751080, "EnableAnimations"), gg7.g1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.K) {
                                vreVar.f(rf6.M0(2131745155, "SendByEnter"), gg7.g1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.I) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    vreVar.g(rf6.M0(2131745958, "RaiseToListen"), rf6.M0(2131745957, "RaiseToListenInfo"), oia.n0, true, true);
                                    return;
                                } else if (i != themeActivity.J) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            vreVar.f(rf6.M0(2131746964, null), oia.A0, true);
                                            return;
                                        } else if (i != themeActivity.H) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                vreVar.g(rf6.M0(2131744853, null), rf6.M0(2131744852, null), themeActivity.getMessagesController().l5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            vreVar.g(rf6.M0(2131751361, "DirectShare"), rf6.M0(2131751360, "DirectShareInfo"), oia.s0, false, true);
                                            return;
                                        }
                                    }
                                    vreVar.g(rf6.M0(2131746963, null), rf6.M0(2131746962, "PauseMusicOnRecordInfo"), oia.z0, true, true);
                                    return;
                                } else {
                                    vreVar.g(rf6.M0(2131747785, "NextMediaTap"), rf6.M0(2131747784, "NextMediaTapInfo"), oia.o0, true, true);
                                    return;
                                }
                            } else {
                                vreVar.g(rf6.M0(2131745956, "RaiseToSpeak"), rf6.M0(2131745955, "RaiseToSpeakInfo"), oia.m0, true, true);
                                return;
                            }
                        }
                        ((j01) view).setProgress(ave.q);
                        return;
                    }
                    xi5 xi5Var = (xi5) view;
                    if (i == themeActivity.a0) {
                        xi5Var.setText(rf6.M0(2131753742, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.h0) {
                        xi5Var.setText(rf6.M0(2131753749, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.k0) {
                        xi5Var.setText(rf6.M0(2131753743, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        xi5Var.setText(rf6.M0(2131745512, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.q0) {
                        if (themeActivity.f == 3) {
                            xi5Var.setText(rf6.M0(2131752782, "BuildMyOwnTheme"));
                            return;
                        } else {
                            xi5Var.setText(rf6.M0(2131751934, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        xi5Var.setText(rf6.M0(2131743604, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.t0) {
                        xi5Var.setText(rf6.M0(2131752149, "ChatList"));
                        return;
                    } else if (i == themeActivity.r0) {
                        xi5Var.setText(rf6.M0(2131752783, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.A0) {
                        xi5Var.setText(rf6.M0(2131752146, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.D0) {
                        xi5Var.setText(rf6.M0(2131745174, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.P0) {
                        xi5Var.setText(rf6.M0(2131754193, null));
                        return;
                    } else if (i == themeActivity.N0) {
                        xi5Var.setText(rf6.M0(2131747297, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.M0) {
                        xi5Var.setText(rf6.M0(2131748266, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.m0) {
                        xi5Var.setText(rf6.M0(2131748077, null));
                        return;
                    } else {
                        return;
                    }
                }
                wxe wxeVar = (wxe) view;
                if (i == themeActivity.V) {
                    String M06 = rf6.M0(2131753747, "AutoNightDisabled");
                    if (ave.o == 0) {
                        z2 = true;
                    }
                    wxeVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.W) {
                    String M07 = rf6.M0(2131753741, "AutoNightScheduled");
                    if (ave.o == 1) {
                        z2 = true;
                    }
                    wxeVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.X) {
                    String M08 = rf6.M0(2131753750, "AutoNightAdaptive");
                    if (ave.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.Y != -1) {
                        z2 = true;
                    }
                    wxeVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.Y) {
                    String M09 = rf6.M0(2131753740, "AutoNightSystemDefault");
                    if (ave.o != 3) {
                        z3 = false;
                    }
                    wxeVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            hse hseVar = (hse) view;
            hseVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                hseVar.setText(rf6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (ave.q * 100.0f))));
                return;
            } else if (i == themeActivity.d0) {
                hseVar.setText(ThemeActivity.E0());
                return;
            } else if (i == themeActivity.C0) {
                hseVar.setText(rf6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                hseVar.setText(rf6.M0(2131748501, "LiteModeInfo"));
                return;
            } else {
                hseVar.setFixedSize(12);
                hseVar.setText("");
                return;
            }
        }
        pte pteVar = (pte) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (ave.o != 0 && ave.J != null) {
                pteVar.c(rf6.M0(2131753738, null), ave.A0(), false, false);
            } else {
                pteVar.c(rf6.M0(2131753738, null), rf6.M0(2131753737, null), false, false);
            }
        } else if (i == themeActivity.e0) {
            int i21 = ave.r;
            int i22 = i21 / 60;
            pteVar.c(rf6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i22), Integer.valueOf(i21 - (i22 * 60))), false, true);
        } else if (i == themeActivity.f0) {
            int i23 = ave.s;
            int i24 = i23 / 60;
            pteVar.c(rf6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i24), Integer.valueOf(i23 - (i24 * 60))), false, false);
        } else if (i == themeActivity.c0) {
            pteVar.c(rf6.M0(2131753735, "AutoNightUpdateLocation"), ave.w, false, false);
        } else if (i == themeActivity.U) {
            int i25 = gg7.g1().getInt("sortContactsBy", 0);
            if (i25 == 0) {
                M02 = rf6.M0(2131751523, "Default");
            } else if (i25 == 1) {
                M02 = rf6.M0(2131744779, "FirstName");
            } else {
                M02 = rf6.M0(2131744778, "LastName");
            }
            pteVar.c(rf6.M0(2131744783, "SortBy"), M02, false, true);
        } else if (i == themeActivity.T) {
            pteVar.b(rf6.M0(2131748906, "ImportContacts"), true);
        } else if (i == themeActivity.O) {
            int i26 = oia.o1;
            if (i26 == 0) {
                M0 = rf6.M0(2131751289, "DistanceUnitsAutomatic");
            } else if (i26 == 1) {
                M0 = rf6.M0(2131751288, "DistanceUnitsKilometers");
            } else {
                M0 = rf6.M0(2131751287, "DistanceUnitsMiles");
            }
            String M010 = rf6.M0(2131751290, "DistanceUnits");
            boolean z4 = themeActivity.W0;
            if (themeActivity.L0 < 0) {
                z3 = false;
            }
            pteVar.c(M010, M0, z4, z3);
            themeActivity.W0 = false;
        } else if (i == themeActivity.P) {
            pteVar.c(rf6.M0(2131745328, null), c0a.a().a, themeActivity.X0, false);
        } else if (i == themeActivity.Q) {
            String M011 = rf6.M0(2131748040, null);
            if (oia.p0) {
                i3 = 2131748038;
            } else {
                i3 = 2131748039;
            }
            pteVar.c(M011, rf6.M0(i3, null), themeActivity.V0, false);
            themeActivity.V0 = false;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        float f2;
        fa7 fa7Var;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        fo5 fo5Var;
        int i7;
        int i8;
        int i9 = 3;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                fa7Var = new pte(context);
                break;
            case 2:
                fa7Var = new hse(context);
                break;
            case 3:
                fa7Var = new iga(context, (dd8) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                bwe.X(textView, ave.A6, null);
                qp8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (rf6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = rf6.a0;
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
                if (z3) {
                    f2 = 21.0f;
                } else {
                    f2 = 23.0f;
                }
                frameLayout.addView(textView, g2i.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                bwe.s(imageView, ave.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232794);
                if (!rf6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, g2i.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                fa7Var = frameLayout;
                break;
            case 5:
                fa7Var = new xi5(context);
                break;
            case 6:
                fa7Var = new mve(this, context);
                break;
            case 7:
                fa7Var = new vre(context);
                break;
            case 8:
                fa7Var = new uve(themeActivity, context);
                break;
            case 9:
                frameLayout = new nve(context, (byte) 0);
                frameLayout.b = new ya2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(pm.M(21.0f), pm.M(10.0f), pm.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    ya2[] ya2VarArr = (ya2[]) frameLayout.b;
                    if (i11 < ya2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ya2 ya2Var = new ya2(context, (byte) 0);
                        ya2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ya2Var.e = textPaint;
                        ya2Var.setWillNotDraw(false);
                        ya2Var.c = z;
                        if (z) {
                            i4 = 2131752147;
                        } else {
                            i4 = 2131752148;
                        }
                        ya2Var.setContentDescription(rf6.M0(i4, null));
                        textPaint.setTextSize(pm.M(13.0f));
                        xa2 xa2Var = new xa2(ya2Var, context);
                        ya2Var.d = xa2Var;
                        xa2Var.setSize(pm.M(20.0f));
                        ya2Var.addView(xa2Var, g2i.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = oia.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        xa2Var.a(z2, false);
                        ya2VarArr[i11] = ya2Var;
                        ya2 ya2Var2 = ((ya2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(ya2Var2, g2i.m(0.5f, -1, -1, i5, 0, 0));
                        ((ya2[]) frameLayout.b)[i11].setOnClickListener(new y6(frameLayout, z, (byte) 3));
                        i11++;
                    } else {
                        fa7Var = frameLayout;
                        break;
                    }
                }
            case 10:
                fa7Var = new iu7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                ove oveVar = new ove(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = oveVar;
                oveVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new dc9(-1, pm.M(148.0f)));
                fa7Var = view;
                break;
            case 12:
                final pve pveVar = new pve(context, null, (byte) 0);
                pveVar.setFocusable(false);
                pveVar.setItemAnimator(null);
                pveVar.setLayoutAnimation(null);
                pveVar.setPadding(pm.M(11.0f), 0, pm.M(11.0f), 0);
                pveVar.setClipToPadding(false);
                l86 l86Var = new l86();
                l86Var.i1(0);
                pveVar.setLayoutManager(l86Var);
                final d0 d0Var = new d0(themeActivity, context);
                pveVar.setAdapter(d0Var);
                pveVar.setOnItemClickListener(new fb9() {
                    @Override
                    public final void f(int i12, View view2) {
                        zue B0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = c0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            B0 = ave.J;
                        } else {
                            B0 = ave.B0();
                        }
                        zue zueVar = B0;
                        d0 d0Var2 = d0Var;
                        if (i12 == d0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new kxe(zueVar, false, 1, false, z8));
                        } else {
                            yue yueVar = (yue) d0Var2.e.get(i12);
                            int i13 = zueVar.c0;
                            int i14 = yueVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                ave.K1(zueVar, z7, i14, view2);
                                e14.r(zueVar, yueVar.a);
                                ave.M1(themeActivity2);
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
                                themeActivity2.presentFragment(new kxe(zueVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = pm.M(52.0f);
                        int i15 = left - M;
                        pve pveVar2 = pveVar;
                        if (i15 < 0) {
                            pveVar2.C0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > pveVar2.getMeasuredWidth()) {
                                pveVar2.C0(i16 - pveVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = pveVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = pveVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                pveVar.setOnItemLongClickListener((hb9) new zs9(this, d0Var, (byte) 16));
                pveVar.setLayoutParams(new dc9(-1, pm.M(62.0f)));
                fa7Var = pveVar;
                break;
            case 13:
                fa7Var = new kve(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                fa7Var = new rre(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                fa7Var = new njb(context, i6);
                break;
            case 16:
                fo5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View j98Var = new j98(context, fo5Var, 0);
                j98Var.setImportantForAccessibility(4);
                fa7Var = j98Var;
                break;
            case 17:
                View ee3Var = new ee3(context, themeActivity, themeActivity.f);
                ee3Var.setFocusable(false);
                ee3Var.setLayoutParams(new dc9(-1, -2));
                fa7Var = ee3Var;
                break;
            case 19:
                fa7Var = new g79(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? rb9Var = new rb9(context, null);
                rb9Var.i3 = new ArrayList();
                rb9Var.k3 = i7;
                rb9Var.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
                rb9Var.setFocusable(false);
                rb9Var.setItemAnimator(null);
                rb9Var.setLayoutAnimation(null);
                l86 l86Var2 = new l86(0, false);
                rb9Var.j3 = l86Var2;
                rb9Var.setLayoutManager(l86Var2);
                rb9Var.setAdapter(new xs(rb9Var, (byte) 0));
                rb9Var.i(new ys(rb9Var, (byte) 0));
                rb9Var.setOnItemClickListener(new ws((Object) rb9Var, themeActivity, context, (byte) 0));
                rb9Var.I1();
                fa7Var = rb9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                fa7Var = new b98(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                fa7 fa7Var2 = new fa7(context);
                fa7Var2.setDelegate(new zs9(this, fa7Var2, (byte) 15));
                fa7Var = fa7Var2;
                break;
            case 23:
                ?? hseVar = new hse(context);
                hseVar.H = -1;
                hseVar.I = 1.0f;
                fa7Var = hseVar;
                break;
        }
        return new rc9(fa7Var);
    }

    @Override
    public final void y(rc9 rc9Var) {
        boolean z;
        if (rc9Var.f == 4) {
            wxe wxeVar = (wxe) rc9Var.a;
            if (rc9Var.b() == ave.o) {
                z = true;
            } else {
                z = false;
            }
            wxeVar.setTypeChecked(z);
        }
    }
}
