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
public final class f0 extends cg9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.O0;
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
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.z0 && i != themeActivity.F0 && i != themeActivity.L0) {
                if (i != themeActivity.w0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.s0 && i != themeActivity.p0 && i != themeActivity.K && i != themeActivity.N0 && i != themeActivity.D0 && i != themeActivity.G0 && i != themeActivity.H0 && i != themeActivity.I0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.n0 && i != themeActivity.x && i != themeActivity.q0 && i != themeActivity.o0 && i != themeActivity.x0 && i != themeActivity.A0 && i != themeActivity.M0 && i != themeActivity.J0 && i != themeActivity.K0 && i != themeActivity.j0) {
                            if (i == themeActivity.f0) {
                                return 6;
                            }
                            if (i != themeActivity.Y && i != themeActivity.H && i != themeActivity.F) {
                                i2 = themeActivity.raiseToListenRow;
                                if (i != i2) {
                                    i3 = themeActivity.pauseOnRecordRow;
                                    if (i != i3 && i != themeActivity.E) {
                                        i4 = themeActivity.pauseOnMediaRow;
                                        if (i != i4 && i != themeActivity.G) {
                                            i5 = themeActivity.sensitiveContentRow;
                                            if (i != i5) {
                                                i6 = themeActivity.textSizeRow;
                                                if (i == i6) {
                                                    return 8;
                                                }
                                                if (i != themeActivity.r0) {
                                                    i7 = themeActivity.nightThemeRow;
                                                    if (i != i7) {
                                                        i8 = themeActivity.browserRow;
                                                        if (i != i8) {
                                                            if (i == themeActivity.t0) {
                                                                return 11;
                                                            }
                                                            if (i != themeActivity.v0) {
                                                                i9 = themeActivity.bubbleRadiusRow;
                                                                if (i != i9) {
                                                                    i10 = themeActivity.backgroundRow;
                                                                    if (i != i10 && i != themeActivity.C0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.E0) {
                                                                                    if (i == themeActivity.y0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.B0) {
                                                                                        return 16;
                                                                                    }
                                                                                    if (i == themeActivity.u0) {
                                                                                        return 17;
                                                                                    }
                                                                                    if (i != themeActivity.I && i != themeActivity.J) {
                                                                                        i14 = themeActivity.appIconSelectorRow;
                                                                                        if (i != i14) {
                                                                                            i15 = themeActivity.changeUserColor;
                                                                                            if (i == i15) {
                                                                                                return 21;
                                                                                            }
                                                                                            if (i == themeActivity.k0) {
                                                                                                return 22;
                                                                                            }
                                                                                            if (i == themeActivity.l0) {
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
    public final void t(eh9 eh9Var, int i) {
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
        int i16 = eh9Var.f;
        View view = eh9Var.a;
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
                                                            cx7 cx7Var = (cx7) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    cx7Var.b(hi6.M0(2131748930, null), hi6.M0(2131748929, null), 2131232039, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (cyb.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = cyb.z0();
                                                            } else {
                                                                M03 = hi6.M0(2131753769, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = cyb.o;
                                                                if (i17 == 1) {
                                                                    M04 = hi6.M0(2131753773, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = hi6.M0(2131753772, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = hi6.M0(2131753782, "AutoNightAdaptive");
                                                                }
                                                                M03 = io4.x(M04, " ", M03);
                                                            }
                                                            cx7Var.b(hi6.M0(2131753770, "AutoNightTheme"), M03, 2131231851, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            dg9 dg9Var = (dg9) view;
                                                            g0 g0Var = (g0) dg9Var.getAdapter();
                                                            g0Var.f();
                                                            int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = g0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((nb6) dg9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                tyb tybVar = (tyb) view;
                                                int i18 = themeActivity.m0;
                                                if (i18 == 1) {
                                                    i13 = 2131748183;
                                                } else if (i18 == 2) {
                                                    i13 = 2131748185;
                                                } else {
                                                    i13 = 2131748187;
                                                }
                                                tybVar.d(hi6.M0(i13, null), false);
                                                return;
                                            }
                                            ((ac8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        jb9 jb9Var = (jb9) view;
                                        if (i == themeActivity.I) {
                                            jb9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            jb9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((vf3) view).a();
                                    return;
                                }
                                wub wubVar = (wub) view;
                                wubVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    wubVar.setSubtitle(null);
                                    int i19 = cyb.k6;
                                    wubVar.g(i19, i19);
                                    String M05 = hi6.M0(2131752525, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    wubVar.o(2131232076, M05, z2);
                                    return;
                                } else if (i != themeActivity.C0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                wubVar.g(cyb.D5, cyb.A6);
                                                wubVar.o(2131232048, hi6.M0(2131744417, null), true);
                                                wubVar.setSubtitle(hi6.M0(2131744416, null));
                                                wubVar.s = 64;
                                                wubVar.x = (byte) 60;
                                                wubVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.E0) {
                                                wubVar.g(cyb.D5, cyb.A6);
                                                wubVar.o(2131232047, hi6.M0(2131744864, null), false);
                                                wubVar.setSubtitle(hi6.M0(2131744890, null));
                                                wubVar.s = 64;
                                                wubVar.x = (byte) 60;
                                                wubVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        wubVar.g(cyb.D5, cyb.A6);
                                        wubVar.o(2131232024, hi6.M0(2131748584, null), true);
                                        wubVar.setSubtitle(hi6.M0(2131748583, null));
                                        wubVar.x = (byte) 60;
                                        wubVar.s = 64;
                                        wubVar.y = 20;
                                        return;
                                    }
                                    wubVar.setSubtitle(null);
                                    int i20 = cyb.k6;
                                    wubVar.g(i20, i20);
                                    wubVar.o(2131232107, hi6.M0(2131751671, null), false);
                                    return;
                                } else {
                                    wubVar.setSubtitle(null);
                                    int i21 = cyb.k6;
                                    wubVar.g(i21, i21);
                                    wubVar.o(2131232410, hi6.M0(2131751240, null), true);
                                    return;
                                }
                            }
                            avb avbVar = (avb) view;
                            if (i == themeActivity.Y) {
                                avbVar.f(hi6.M0(2131753777, "AutoNightLocation"), cyb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                avbVar.f(hi6.M0(2131751116, "EnableAnimations"), lj7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                avbVar.f(hi6.M0(2131745266, "SendByEnter"), lj7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    avbVar.g(hi6.M0(2131746069, "RaiseToListen"), hi6.M0(2131746068, "RaiseToListenInfo"), goa.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            avbVar.f(hi6.M0(2131747074, null), goa.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                avbVar.g(hi6.M0(2131744964, null), hi6.M0(2131744963, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            avbVar.g(hi6.M0(2131751397, "DirectShare"), hi6.M0(2131751396, "DirectShareInfo"), goa.t0, false, true);
                                            return;
                                        }
                                    }
                                    avbVar.g(hi6.M0(2131747073, null), hi6.M0(2131747072, "PauseMusicOnRecordInfo"), goa.A0, true, true);
                                    return;
                                } else {
                                    avbVar.g(hi6.M0(2131747895, "NextMediaTap"), hi6.M0(2131747894, "NextMediaTapInfo"), goa.p0, true, true);
                                    return;
                                }
                            } else {
                                avbVar.g(hi6.M0(2131746067, "RaiseToSpeak"), hi6.M0(2131746066, "RaiseToSpeakInfo"), goa.n0, true, true);
                                return;
                            }
                        }
                        ((l01) view).setProgress(cyb.q);
                        return;
                    }
                    vl5 vl5Var = (vl5) view;
                    if (i == themeActivity.X) {
                        vl5Var.setText(hi6.M0(2131753774, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        vl5Var.setText(hi6.M0(2131753781, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        vl5Var.setText(hi6.M0(2131753775, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        vl5Var.setText(hi6.M0(2131745623, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.n0) {
                        if (themeActivity.f == 3) {
                            vl5Var.setText(hi6.M0(2131752814, "BuildMyOwnTheme"));
                            return;
                        } else {
                            vl5Var.setText(hi6.M0(2131751970, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        vl5Var.setText(hi6.M0(2131743747, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.q0) {
                        vl5Var.setText(hi6.M0(2131752184, "ChatList"));
                        return;
                    } else if (i == themeActivity.o0) {
                        vl5Var.setText(hi6.M0(2131752815, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.x0) {
                        vl5Var.setText(hi6.M0(2131752181, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.A0) {
                        vl5Var.setText(hi6.M0(2131745285, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.M0) {
                        vl5Var.setText(hi6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.K0) {
                        vl5Var.setText(hi6.M0(2131747407, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.J0) {
                        vl5Var.setText(hi6.M0(2131748378, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.j0) {
                        vl5Var.setText(hi6.M0(2131748189, null));
                        return;
                    } else {
                        return;
                    }
                }
                i1c i1cVar = (i1c) view;
                if (i == themeActivity.S) {
                    String M06 = hi6.M0(2131753779, "AutoNightDisabled");
                    if (cyb.o == 0) {
                        z2 = true;
                    }
                    i1cVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = hi6.M0(2131753773, "AutoNightScheduled");
                    if (cyb.o == 1) {
                        z2 = true;
                    }
                    i1cVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = hi6.M0(2131753782, "AutoNightAdaptive");
                    if (cyb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    i1cVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = hi6.M0(2131753772, "AutoNightSystemDefault");
                    if (cyb.o != 3) {
                        z3 = false;
                    }
                    i1cVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            mvb mvbVar = (mvb) view;
            mvbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                mvbVar.setText(hi6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (cyb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                mvbVar.setText(ThemeActivity.y0());
                return;
            } else if (i == themeActivity.z0) {
                mvbVar.setText(hi6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                mvbVar.setText(hi6.M0(2131748583, "LiteModeInfo"));
                return;
            } else {
                mvbVar.setFixedSize(12);
                mvbVar.setText("");
                return;
            }
        }
        uwb uwbVar = (uwb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (cyb.o != 0 && cyb.J != null) {
                uwbVar.c(hi6.M0(2131753770, null), cyb.z0(), false, false);
            } else {
                uwbVar.c(hi6.M0(2131753770, null), hi6.M0(2131753769, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i22 = cyb.r;
            int i23 = i22 / 60;
            uwbVar.c(hi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i24 = cyb.s;
            int i25 = i24 / 60;
            uwbVar.c(hi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i25), Integer.valueOf(i24 - (i25 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            uwbVar.c(hi6.M0(2131753767, "AutoNightUpdateLocation"), cyb.w, false, false);
        } else if (i == themeActivity.R) {
            int i26 = lj7.e1().getInt("sortContactsBy", 0);
            if (i26 == 0) {
                M02 = hi6.M0(2131751559, "Default");
            } else if (i26 == 1) {
                M02 = hi6.M0(2131744921, "FirstName");
            } else {
                M02 = hi6.M0(2131744920, "LastName");
            }
            uwbVar.c(hi6.M0(2131744925, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            uwbVar.b(hi6.M0(2131748985, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i27 = goa.o1;
            if (i27 == 0) {
                M0 = hi6.M0(2131751325, "DistanceUnitsAutomatic");
            } else if (i27 == 1) {
                M0 = hi6.M0(2131751324, "DistanceUnitsKilometers");
            } else {
                M0 = hi6.M0(2131751323, "DistanceUnitsMiles");
            }
            String M010 = hi6.M0(2131751326, "DistanceUnits");
            boolean z4 = themeActivity.T0;
            if (themeActivity.I0 < 0) {
                z3 = false;
            }
            uwbVar.c(M010, M0, z4, z3);
            themeActivity.T0 = false;
        } else if (i == themeActivity.M) {
            uwbVar.c(hi6.M0(2131745439, null), y4a.a().a, themeActivity.U0, false);
        } else if (i == themeActivity.N) {
            String M011 = hi6.M0(2131748150, null);
            if (goa.q0) {
                i3 = 2131748148;
            } else {
                i3 = 2131748149;
            }
            uwbVar.c(M011, hi6.M0(i3, null), themeActivity.S0, false);
            themeActivity.S0 = false;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        nd7 nd7Var;
        int i6;
        fr5 fr5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                nd7Var = new uwb(context);
                break;
            case 2:
                nd7Var = new mvb(context);
                break;
            case 3:
                nd7Var = new zla(context, (ps9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                ezb.X(textView, cyb.A6, null);
                ct8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (hi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = hi6.a0;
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
                frameLayout.addView(textView, h3f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                ezb.s(imageView, cyb.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232789);
                if (!hi6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, h3f.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                nd7Var = frameLayout;
                break;
            case 5:
                nd7Var = new vl5(context);
                break;
            case 6:
                nd7Var = new pyb(this, context);
                break;
            case 7:
                nd7Var = new avb(context);
                break;
            case 8:
                nd7Var = new xyb(themeActivity, context);
                break;
            case 9:
                frameLayout = new qyb(context, (byte) 0);
                frameLayout.b = new rc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    rc2[] rc2VarArr = (rc2[]) frameLayout.b;
                    if (i11 >= rc2VarArr.length) {
                        nd7Var = frameLayout;
                        break;
                    } else {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        rc2 rc2Var = new rc2(context, (byte) 0);
                        rc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rc2Var.e = textPaint;
                        rc2Var.setWillNotDraw(false);
                        rc2Var.c = z;
                        if (z) {
                            i4 = 2131752182;
                        } else {
                            i4 = 2131752183;
                        }
                        rc2Var.setContentDescription(hi6.M0(i4, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        qc2 qc2Var = new qc2(rc2Var, context);
                        rc2Var.d = qc2Var;
                        qc2Var.setSize(bm.M(20.0f));
                        rc2Var.addView(qc2Var, h3f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = goa.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        qc2Var.a(z2, false);
                        rc2VarArr[i11] = rc2Var;
                        rc2 rc2Var2 = ((rc2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(rc2Var2, h3f.m(0.5f, -1, -1, i5, 0, 0));
                        ((rc2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    }
                }
            case 10:
                nd7Var = new cx7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                ryb rybVar = new ryb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = rybVar;
                rybVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new qg9(-1, bm.M(148.0f)));
                nd7Var = view;
                break;
            case 12:
                final syb sybVar = new syb(context, null, (byte) 0);
                sybVar.setFocusable(false);
                sybVar.setItemAnimator(null);
                sybVar.setLayoutAnimation(null);
                sybVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                sybVar.setClipToPadding(false);
                nb6 nb6Var = new nb6();
                nb6Var.i1(0);
                sybVar.setLayoutManager(nb6Var);
                final g0 g0Var = new g0(themeActivity, context);
                sybVar.setAdapter(g0Var);
                sybVar.setOnItemClickListener(new rf9() {
                    @Override
                    public final void c(int i12, View view2) {
                        byb A0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            A0 = cyb.J;
                        } else {
                            A0 = cyb.A0();
                        }
                        byb bybVar = A0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new w0c(bybVar, false, 1, false, z8));
                        } else {
                            ayb aybVar = (ayb) g0Var2.e.get(i12);
                            int i13 = bybVar.Z;
                            int i14 = aybVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                cyb.J1(bybVar, z7, i14, view2);
                                e24.q(bybVar, aybVar.a);
                                cyb.L1(themeActivity2);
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
                                themeActivity2.presentFragment(new w0c(bybVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = bm.M(52.0f);
                        int i15 = left - M;
                        syb sybVar2 = sybVar;
                        if (i15 < 0) {
                            sybVar2.B0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > sybVar2.getMeasuredWidth()) {
                                sybVar2.B0(i16 - sybVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = sybVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = sybVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                sybVar.setOnItemLongClickListener((tf9) new x0a(this, g0Var, (byte) 14));
                sybVar.setLayoutParams(new qg9(-1, bm.M(62.0f)));
                nd7Var = sybVar;
                break;
            case 13:
                frameLayout = new nyb(themeActivity, context);
                nd7Var = frameLayout;
                break;
            case 14:
            case 18:
            default:
                nd7Var = new wub(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new mqb(context, i6);
                nd7Var = frameLayout;
                break;
            case 16:
                fr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                frameLayout = new lc8(context, fr5Var, 0);
                frameLayout.setImportantForAccessibility(4);
                nd7Var = frameLayout;
                break;
            case 17:
                frameLayout = new vf3(context, themeActivity, themeActivity.f);
                frameLayout.setFocusable(false);
                frameLayout.setLayoutParams(new qg9(-1, -2));
                nd7Var = frameLayout;
                break;
            case 19:
                nd7Var = new jb9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new dg9(context, null);
                frameLayout.g3 = new ArrayList();
                frameLayout.i3 = i7;
                frameLayout.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                frameLayout.setFocusable(false);
                frameLayout.setItemAnimator(null);
                frameLayout.setLayoutAnimation(null);
                nb6 nb6Var2 = new nb6(0, false);
                frameLayout.h3 = nb6Var2;
                frameLayout.setLayoutManager(nb6Var2);
                frameLayout.setAdapter(new js(frameLayout, (byte) 0));
                frameLayout.i(new ks(frameLayout, (byte) 0));
                frameLayout.setOnItemClickListener(new is((Object) frameLayout, themeActivity, context, (byte) 0));
                frameLayout.G1();
                nd7Var = frameLayout;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                nd7Var = new ac8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                nd7 nd7Var2 = new nd7(context);
                nd7Var2.setDelegate(new x0a(this, nd7Var2, (byte) 13));
                nd7Var = nd7Var2;
                break;
            case 23:
                ?? mvbVar = new mvb(context);
                mvbVar.E = -1;
                mvbVar.F = 1.0f;
                nd7Var = mvbVar;
                break;
        }
        return new eh9(nd7Var);
    }

    @Override
    public final void y(eh9 eh9Var) {
        boolean z;
        if (eh9Var.f == 4) {
            i1c i1cVar = (i1c) eh9Var.a;
            if (eh9Var.b() == cyb.o) {
                z = true;
            } else {
                z = false;
            }
            i1cVar.setTypeChecked(z);
        }
    }
}
