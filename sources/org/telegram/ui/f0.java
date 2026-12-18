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
public final class f0 extends an9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
    public final void t(co9 co9Var, int i) {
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
        int i16 = co9Var.f;
        View view = co9Var.a;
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
                                                            g38 g38Var = (g38) view;
                                                            i14 = themeActivity.nightThemeRow;
                                                            if (i != i14) {
                                                                i15 = themeActivity.browserRow;
                                                                if (i == i15) {
                                                                    g38Var.b(on6.M0(2131748894, null), on6.M0(2131748893, null), 2131232043, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            if (j6c.o != 0) {
                                                                z2 = true;
                                                            }
                                                            if (z2) {
                                                                M03 = j6c.z0();
                                                            } else {
                                                                M03 = on6.M0(2131753769, "AutoNightThemeOff");
                                                            }
                                                            if (z2) {
                                                                int i17 = j6c.o;
                                                                if (i17 == 1) {
                                                                    M04 = on6.M0(2131753773, "AutoNightScheduled");
                                                                } else if (i17 == 3) {
                                                                    M04 = on6.M0(2131753772, "AutoNightSystemDefault");
                                                                } else {
                                                                    M04 = on6.M0(2131753782, "AutoNightAdaptive");
                                                                }
                                                                M03 = ny6.m(M04, " ", M03);
                                                            }
                                                            g38Var.b(on6.M0(2131753770, "AutoNightTheme"), M03, 2131231855, z2, 0, false, true, false);
                                                            return;
                                                        case 11:
                                                            if (this.d) {
                                                                themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                                this.d = false;
                                                                return;
                                                            }
                                                            return;
                                                        case 12:
                                                            bn9 bn9Var = (bn9) view;
                                                            g0 g0Var = (g0) bn9Var.getAdapter();
                                                            g0Var.f();
                                                            int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                            if (indexOf == -1) {
                                                                indexOf = g0Var.b() - 1;
                                                            }
                                                            if (indexOf != -1) {
                                                                ((ug6) bn9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - cm.M(42.0f));
                                                                return;
                                                            }
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                b7c b7cVar = (b7c) view;
                                                int i18 = themeActivity.p0;
                                                if (i18 == 1) {
                                                    i13 = 2131748147;
                                                } else if (i18 == 2) {
                                                    i13 = 2131748149;
                                                } else {
                                                    i13 = 2131748151;
                                                }
                                                b7cVar.d(on6.M0(i13, null), false);
                                                return;
                                            }
                                            ((ui8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        hi9 hi9Var = (hi9) view;
                                        if (i == themeActivity.L) {
                                            hi9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            hi9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((th3) view).a();
                                    return;
                                }
                                b3c b3cVar = (b3c) view;
                                b3cVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    b3cVar.setSubtitle(null);
                                    int i19 = j6c.k6;
                                    b3cVar.g(i19, i19);
                                    String M05 = on6.M0(2131752525, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    b3cVar.o(2131232080, M05, z2);
                                    return;
                                } else if (i != themeActivity.F0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                b3cVar.g(j6c.D5, j6c.A6);
                                                b3cVar.o(2131232052, on6.M0(2131744381, null), true);
                                                b3cVar.setSubtitle(on6.M0(2131744380, null));
                                                b3cVar.s = 64;
                                                b3cVar.x = (byte) 60;
                                                b3cVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.H0) {
                                                b3cVar.g(j6c.D5, j6c.A6);
                                                b3cVar.o(2131232051, on6.M0(2131744828, null), false);
                                                b3cVar.setSubtitle(on6.M0(2131744854, null));
                                                b3cVar.s = 64;
                                                b3cVar.x = (byte) 60;
                                                b3cVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        b3cVar.g(j6c.D5, j6c.A6);
                                        b3cVar.o(2131232028, on6.M0(2131748548, null), true);
                                        b3cVar.setSubtitle(on6.M0(2131748547, null));
                                        b3cVar.x = (byte) 60;
                                        b3cVar.s = 64;
                                        b3cVar.y = 20;
                                        return;
                                    }
                                    b3cVar.setSubtitle(null);
                                    int i20 = j6c.k6;
                                    b3cVar.g(i20, i20);
                                    b3cVar.o(2131232111, on6.M0(2131751671, null), false);
                                    return;
                                } else {
                                    b3cVar.setSubtitle(null);
                                    int i21 = j6c.k6;
                                    b3cVar.g(i21, i21);
                                    b3cVar.o(2131232414, on6.M0(2131751240, null), true);
                                    return;
                                }
                            }
                            f3c f3cVar = (f3c) view;
                            if (i == themeActivity.b0) {
                                f3cVar.f(on6.M0(2131753777, "AutoNightLocation"), j6c.p, true);
                                return;
                            } else if (i == themeActivity.R) {
                                f3cVar.f(on6.M0(2131751116, "EnableAnimations"), ep7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.K) {
                                f3cVar.f(on6.M0(2131745230, "SendByEnter"), ep7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.I) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    f3cVar.g(on6.M0(2131746033, "RaiseToListen"), on6.M0(2131746032, "RaiseToListenInfo"), hwa.o0, true, true);
                                    return;
                                } else if (i != themeActivity.J) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            f3cVar.f(on6.M0(2131747038, null), hwa.B0, true);
                                            return;
                                        } else if (i != themeActivity.H) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                f3cVar.g(on6.M0(2131744928, null), on6.M0(2131744927, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            f3cVar.g(on6.M0(2131751397, "DirectShare"), on6.M0(2131751396, "DirectShareInfo"), hwa.t0, false, true);
                                            return;
                                        }
                                    }
                                    f3cVar.g(on6.M0(2131747037, null), on6.M0(2131747036, "PauseMusicOnRecordInfo"), hwa.A0, true, true);
                                    return;
                                } else {
                                    f3cVar.g(on6.M0(2131747859, "NextMediaTap"), on6.M0(2131747858, "NextMediaTapInfo"), hwa.p0, true, true);
                                    return;
                                }
                            } else {
                                f3cVar.g(on6.M0(2131746031, "RaiseToSpeak"), on6.M0(2131746030, "RaiseToSpeakInfo"), hwa.n0, true, true);
                                return;
                            }
                        }
                        ((b11) view).setProgress(j6c.q);
                        return;
                    }
                    qq5 qq5Var = (qq5) view;
                    if (i == themeActivity.a0) {
                        qq5Var.setText(on6.M0(2131753774, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.h0) {
                        qq5Var.setText(on6.M0(2131753781, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.k0) {
                        qq5Var.setText(on6.M0(2131753775, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        qq5Var.setText(on6.M0(2131745587, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.q0) {
                        if (themeActivity.f == 3) {
                            qq5Var.setText(on6.M0(2131752814, "BuildMyOwnTheme"));
                            return;
                        } else {
                            qq5Var.setText(on6.M0(2131751970, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        qq5Var.setText(on6.M0(2131743711, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.t0) {
                        qq5Var.setText(on6.M0(2131752184, "ChatList"));
                        return;
                    } else if (i == themeActivity.r0) {
                        qq5Var.setText(on6.M0(2131752815, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.A0) {
                        qq5Var.setText(on6.M0(2131752181, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.D0) {
                        qq5Var.setText(on6.M0(2131745249, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.P0) {
                        qq5Var.setText(on6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.N0) {
                        qq5Var.setText(on6.M0(2131747371, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.M0) {
                        qq5Var.setText(on6.M0(2131748342, "MediaAndSoundSettings"));
                        return;
                    } else if (i == themeActivity.m0) {
                        qq5Var.setText(on6.M0(2131748153, null));
                        return;
                    } else {
                        return;
                    }
                }
                r9c r9cVar = (r9c) view;
                if (i == themeActivity.V) {
                    String M06 = on6.M0(2131753779, "AutoNightDisabled");
                    if (j6c.o == 0) {
                        z2 = true;
                    }
                    r9cVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.W) {
                    String M07 = on6.M0(2131753773, "AutoNightScheduled");
                    if (j6c.o == 1) {
                        z2 = true;
                    }
                    r9cVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.X) {
                    String M08 = on6.M0(2131753782, "AutoNightAdaptive");
                    if (j6c.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.Y != -1) {
                        z2 = true;
                    }
                    r9cVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.Y) {
                    String M09 = on6.M0(2131753772, "AutoNightSystemDefault");
                    if (j6c.o != 3) {
                        z3 = false;
                    }
                    r9cVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            r3c r3cVar = (r3c) view;
            r3cVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                r3cVar.setText(on6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (j6c.q * 100.0f))));
                return;
            } else if (i == themeActivity.d0) {
                r3cVar.setText(ThemeActivity.F0());
                return;
            } else if (i == themeActivity.C0) {
                r3cVar.setText(on6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                r3cVar.setText(on6.M0(2131748547, "LiteModeInfo"));
                return;
            } else {
                r3cVar.setFixedSize(12);
                r3cVar.setText("");
                return;
            }
        }
        z4c z4cVar = (z4c) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (j6c.o != 0 && j6c.J != null) {
                z4cVar.c(on6.M0(2131753770, null), j6c.z0(), false, false);
            } else {
                z4cVar.c(on6.M0(2131753770, null), on6.M0(2131753769, null), false, false);
            }
        } else if (i == themeActivity.e0) {
            int i22 = j6c.r;
            int i23 = i22 / 60;
            z4cVar.c(on6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, true);
        } else if (i == themeActivity.f0) {
            int i24 = j6c.s;
            int i25 = i24 / 60;
            z4cVar.c(on6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i25), Integer.valueOf(i24 - (i25 * 60))), false, false);
        } else if (i == themeActivity.c0) {
            z4cVar.c(on6.M0(2131753767, "AutoNightUpdateLocation"), j6c.w, false, false);
        } else if (i == themeActivity.U) {
            int i26 = ep7.e1().getInt("sortContactsBy", 0);
            if (i26 == 0) {
                M02 = on6.M0(2131751559, "Default");
            } else if (i26 == 1) {
                M02 = on6.M0(2131744885, "FirstName");
            } else {
                M02 = on6.M0(2131744884, "LastName");
            }
            z4cVar.c(on6.M0(2131744889, "SortBy"), M02, false, true);
        } else if (i == themeActivity.T) {
            z4cVar.b(on6.M0(2131748949, "ImportContacts"), true);
        } else if (i == themeActivity.O) {
            int i27 = hwa.o1;
            if (i27 == 0) {
                M0 = on6.M0(2131751325, "DistanceUnitsAutomatic");
            } else if (i27 == 1) {
                M0 = on6.M0(2131751324, "DistanceUnitsKilometers");
            } else {
                M0 = on6.M0(2131751323, "DistanceUnitsMiles");
            }
            String M010 = on6.M0(2131751326, "DistanceUnits");
            boolean z4 = themeActivity.W0;
            if (themeActivity.L0 < 0) {
                z3 = false;
            }
            z4cVar.c(M010, M0, z4, z3);
            themeActivity.W0 = false;
        } else if (i == themeActivity.P) {
            z4cVar.c(on6.M0(2131745403, null), sca.a().a, themeActivity.X0, false);
        } else if (i == themeActivity.Q) {
            String M011 = on6.M0(2131748114, null);
            if (hwa.q0) {
                i3 = 2131748112;
            } else {
                i3 = 2131748113;
            }
            z4cVar.c(M011, on6.M0(i3, null), themeActivity.V0, false);
            themeActivity.V0 = false;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        gj7 gj7Var;
        int i6;
        aw5 aw5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                gj7Var = new z4c(context);
                break;
            case 2:
                gj7Var = new r3c(context);
                break;
            case 3:
                gj7Var = new aua(context, (le9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                m7c.X(textView, j6c.A6, null);
                wz8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (on6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = on6.a0;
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
                frameLayout.addView(textView, zdf.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                m7c.s(imageView, j6c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232793);
                if (!on6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, zdf.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                gj7Var = frameLayout;
                break;
            case 5:
                gj7Var = new qq5(context);
                break;
            case 6:
                gj7Var = new x6c(this, context);
                break;
            case 7:
                gj7Var = new f3c(context);
                break;
            case 8:
                gj7Var = new f7c(themeActivity, context);
                break;
            case 9:
                frameLayout = new y6c(context, (byte) 0);
                frameLayout.b = new ud2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(cm.M(21.0f), cm.M(10.0f), cm.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    ud2[] ud2VarArr = (ud2[]) frameLayout.b;
                    if (i11 >= ud2VarArr.length) {
                        gj7Var = frameLayout;
                        break;
                    } else {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ud2 ud2Var = new ud2(context, (byte) 0);
                        ud2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ud2Var.e = textPaint;
                        ud2Var.setWillNotDraw(false);
                        ud2Var.c = z;
                        if (z) {
                            i4 = 2131752182;
                        } else {
                            i4 = 2131752183;
                        }
                        ud2Var.setContentDescription(on6.M0(i4, null));
                        textPaint.setTextSize(cm.M(13.0f));
                        td2 td2Var = new td2(ud2Var, context);
                        ud2Var.d = td2Var;
                        td2Var.setSize(cm.M(20.0f));
                        ud2Var.addView(td2Var, zdf.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = hwa.l1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        td2Var.a(z2, false);
                        ud2VarArr[i11] = ud2Var;
                        ud2 ud2Var2 = ((ud2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(ud2Var2, zdf.m(0.5f, -1, -1, i5, 0, 0));
                        ((ud2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    }
                }
            case 10:
                gj7Var = new g38(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                z6c z6cVar = new z6c(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = z6cVar;
                z6cVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new on9(-1, cm.M(148.0f)));
                gj7Var = view;
                break;
            case 12:
                final a7c a7cVar = new a7c(context, null, (byte) 0);
                a7cVar.setFocusable(false);
                a7cVar.setItemAnimator(null);
                a7cVar.setLayoutAnimation(null);
                a7cVar.setPadding(cm.M(11.0f), 0, cm.M(11.0f), 0);
                a7cVar.setClipToPadding(false);
                ug6 ug6Var = new ug6();
                ug6Var.i1(0);
                a7cVar.setLayoutManager(ug6Var);
                final g0 g0Var = new g0(themeActivity, context);
                a7cVar.setAdapter(g0Var);
                a7cVar.setOnItemClickListener(new pm9() {
                    @Override
                    public final void d(int i12, View view2) {
                        i6c A0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            A0 = j6c.J;
                        } else {
                            A0 = j6c.A0();
                        }
                        i6c i6cVar = A0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new f9c(i6cVar, false, 1, false, z8));
                        } else {
                            h6c h6cVar = (h6c) g0Var2.e.get(i12);
                            int i13 = i6cVar.c0;
                            int i14 = h6cVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                j6c.J1(i6cVar, z7, i14, view2);
                                a54.q(i6cVar, h6cVar.a);
                                j6c.L1(themeActivity2);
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
                                themeActivity2.presentFragment(new f9c(i6cVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = cm.M(52.0f);
                        int i15 = left - M;
                        a7c a7cVar2 = a7cVar;
                        if (i15 < 0) {
                            a7cVar2.C0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > a7cVar2.getMeasuredWidth()) {
                                a7cVar2.C0(i16 - a7cVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = a7cVar2.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = a7cVar2.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                a7cVar.setOnItemLongClickListener((rm9) new g8a(this, g0Var, (byte) 15));
                a7cVar.setLayoutParams(new on9(-1, cm.M(62.0f)));
                gj7Var = a7cVar;
                break;
            case 13:
                frameLayout = new v6c(themeActivity, context);
                gj7Var = frameLayout;
                break;
            case 14:
            case 18:
            default:
                gj7Var = new b3c(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new tyb(context, i6);
                gj7Var = frameLayout;
                break;
            case 16:
                aw5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                frameLayout = new ej8(context, aw5Var, 0);
                frameLayout.setImportantForAccessibility(4);
                gj7Var = frameLayout;
                break;
            case 17:
                frameLayout = new th3(context, themeActivity, themeActivity.f);
                frameLayout.setFocusable(false);
                frameLayout.setLayoutParams(new on9(-1, -2));
                gj7Var = frameLayout;
                break;
            case 19:
                gj7Var = new hi9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                frameLayout = new bn9(context, null);
                frameLayout.j3 = new ArrayList();
                frameLayout.l3 = i7;
                frameLayout.setPadding(0, cm.M(12.0f), 0, cm.M(12.0f));
                frameLayout.setFocusable(false);
                frameLayout.setItemAnimator(null);
                frameLayout.setLayoutAnimation(null);
                ug6 ug6Var2 = new ug6(0, false);
                frameLayout.k3 = ug6Var2;
                frameLayout.setLayoutManager(ug6Var2);
                frameLayout.setAdapter(new ks(frameLayout, (byte) 0));
                frameLayout.i(new ls(frameLayout, (byte) 0));
                frameLayout.setOnItemClickListener(new js((Object) frameLayout, themeActivity, context, (byte) 0));
                frameLayout.G1();
                gj7Var = frameLayout;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                gj7Var = new ui8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                gj7 gj7Var2 = new gj7(context);
                gj7Var2.setDelegate(new g8a(this, gj7Var2, (byte) 14));
                gj7Var = gj7Var2;
                break;
            case 23:
                ?? r3cVar = new r3c(context);
                r3cVar.H = -1;
                r3cVar.I = 1.0f;
                gj7Var = r3cVar;
                break;
        }
        return new co9(gj7Var);
    }

    @Override
    public final void y(co9 co9Var) {
        boolean z;
        if (co9Var.f == 4) {
            r9c r9cVar = (r9c) co9Var.a;
            if (co9Var.b() == j6c.o) {
                z = true;
            } else {
                z = false;
            }
            r9cVar.setTypeChecked(z);
        }
    }
}
