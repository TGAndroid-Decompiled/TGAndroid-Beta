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
public final class f0 extends xe9 {
    public final Context c;
    public boolean d = true;
    public final ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.K0;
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
            if (i != themeActivity.g0 && i != themeActivity.a0 && i != themeActivity.v0 && i != themeActivity.B0 && i != themeActivity.H0) {
                if (i != themeActivity.s0 && i != themeActivity.W && i != themeActivity.d0 && i != themeActivity.P && i != themeActivity.i0 && i != themeActivity.o0 && i != themeActivity.l0 && i != themeActivity.K && i != themeActivity.J0 && i != themeActivity.z0 && i != themeActivity.C0 && i != themeActivity.D0 && i != themeActivity.E0) {
                    if (i != themeActivity.S && i != themeActivity.T && i != themeActivity.U && i != themeActivity.V) {
                        if (i != themeActivity.X && i != themeActivity.e0 && i != themeActivity.h0 && i != themeActivity.y && i != themeActivity.j0 && i != themeActivity.x && i != themeActivity.m0 && i != themeActivity.k0 && i != themeActivity.t0 && i != themeActivity.w0 && i != themeActivity.I0 && i != themeActivity.F0 && i != themeActivity.G0) {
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
                                                                    if (i != i10 && i != themeActivity.y0) {
                                                                        i11 = themeActivity.createNewThemeRow;
                                                                        if (i != i11) {
                                                                            i12 = themeActivity.liteModeRow;
                                                                            if (i != i12) {
                                                                                i13 = themeActivity.stickersRow;
                                                                                if (i != i13 && i != themeActivity.A0) {
                                                                                    if (i == themeActivity.u0) {
                                                                                        return 15;
                                                                                    }
                                                                                    if (i == themeActivity.x0) {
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
    public final void t(zf9 zf9Var, int i) {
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
        int i15 = zf9Var.f;
        View view = zf9Var.a;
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
                                                        cw7 cw7Var = (cw7) view;
                                                        i13 = themeActivity.nightThemeRow;
                                                        if (i != i13) {
                                                            i14 = themeActivity.browserRow;
                                                            if (i == i14) {
                                                                cw7Var.b(jh6.M0(2131748939, null), jh6.M0(2131748938, null), 2131232039, themeActivity.getMessagesController().S2(), 0, false, true, false);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        if (jwb.o != 0) {
                                                            z2 = true;
                                                        }
                                                        if (z2) {
                                                            M03 = jwb.B0();
                                                        } else {
                                                            M03 = jh6.M0(2131753769, "AutoNightThemeOff");
                                                        }
                                                        if (z2) {
                                                            int i16 = jwb.o;
                                                            if (i16 == 1) {
                                                                M04 = jh6.M0(2131753773, "AutoNightScheduled");
                                                            } else if (i16 == 3) {
                                                                M04 = jh6.M0(2131753772, "AutoNightSystemDefault");
                                                            } else {
                                                                M04 = jh6.M0(2131753782, "AutoNightAdaptive");
                                                            }
                                                            M03 = ah4.y(M04, " ", M03);
                                                        }
                                                        cw7Var.b(jh6.M0(2131753770, "AutoNightTheme"), M03, 2131231851, z2, 0, false, true, false);
                                                        return;
                                                    case 11:
                                                        if (this.d) {
                                                            themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                                                            this.d = false;
                                                            return;
                                                        }
                                                        return;
                                                    case 12:
                                                        ye9 ye9Var = (ye9) view;
                                                        g0 g0Var = (g0) ye9Var.getAdapter();
                                                        g0Var.f();
                                                        int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                                                        if (indexOf == -1) {
                                                            indexOf = g0Var.b() - 1;
                                                        }
                                                        if (indexOf != -1) {
                                                            ((pa6) ye9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - am.M(42.0f));
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        return;
                                                }
                                            }
                                            ((va8) view).set(themeActivity.getUserConfig().f());
                                            return;
                                        }
                                        fa9 fa9Var = (fa9) view;
                                        if (i == themeActivity.I) {
                                            fa9Var.b("save media only from peer chats", "", true, false);
                                            return;
                                        } else {
                                            fa9Var.b("save media from all chats", "", true, false);
                                            return;
                                        }
                                    }
                                    ((if3) view).a();
                                    return;
                                }
                                btb btbVar = (btb) view;
                                btbVar.x = (byte) 48;
                                i8 = themeActivity.backgroundRow;
                                if (i == i8) {
                                    btbVar.setSubtitle(null);
                                    int i17 = jwb.q6;
                                    btbVar.g(i17, i17);
                                    String M05 = jh6.M0(2131752525, null);
                                    i12 = themeActivity.changeUserColor;
                                    if (i12 >= 0) {
                                        z2 = true;
                                    }
                                    btbVar.o(2131232076, M05, z2);
                                    return;
                                } else if (i != themeActivity.y0) {
                                    i9 = themeActivity.createNewThemeRow;
                                    if (i != i9) {
                                        i10 = themeActivity.liteModeRow;
                                        if (i != i10) {
                                            i11 = themeActivity.stickersRow;
                                            if (i == i11) {
                                                btbVar.g(jwb.J5, jwb.G6);
                                                btbVar.o(2131232048, jh6.M0(2131744433, null), true);
                                                btbVar.setSubtitle(jh6.M0(2131744432, null));
                                                btbVar.s = 64;
                                                btbVar.x = (byte) 60;
                                                btbVar.y = 20;
                                                return;
                                            } else if (i == themeActivity.A0) {
                                                btbVar.g(jwb.J5, jwb.G6);
                                                btbVar.o(2131232047, jh6.M0(2131744880, null), false);
                                                btbVar.setSubtitle(jh6.M0(2131744906, null));
                                                btbVar.s = 64;
                                                btbVar.x = (byte) 60;
                                                btbVar.y = 20;
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        btbVar.g(jwb.J5, jwb.G6);
                                        btbVar.o(2131232024, jh6.M0(2131748593, null), true);
                                        btbVar.setSubtitle(jh6.M0(2131748592, null));
                                        btbVar.x = (byte) 60;
                                        btbVar.s = 64;
                                        btbVar.y = 20;
                                        return;
                                    }
                                    btbVar.setSubtitle(null);
                                    int i18 = jwb.q6;
                                    btbVar.g(i18, i18);
                                    btbVar.o(2131232107, jh6.M0(2131751671, null), false);
                                    return;
                                } else {
                                    btbVar.setSubtitle(null);
                                    int i19 = jwb.q6;
                                    btbVar.g(i19, i19);
                                    btbVar.o(2131232410, jh6.M0(2131751240, null), true);
                                    return;
                                }
                            }
                            ftb ftbVar = (ftb) view;
                            if (i == themeActivity.Y) {
                                ftbVar.f(jh6.M0(2131753777, "AutoNightLocation"), jwb.p, true);
                                return;
                            } else if (i == themeActivity.O) {
                                ftbVar.f(jh6.M0(2131751116, "EnableAnimations"), li7.e1().getBoolean("view_animations", true), true);
                                return;
                            } else if (i == themeActivity.H) {
                                ftbVar.f(jh6.M0(2131745282, "SendByEnter"), li7.e1().getBoolean("send_by_enter", false), true);
                                return;
                            } else if (i != themeActivity.F) {
                                i4 = themeActivity.raiseToListenRow;
                                if (i == i4) {
                                    ftbVar.g(jh6.M0(2131746085, "RaiseToListen"), jh6.M0(2131746084, "RaiseToListenInfo"), uma.o0, true, true);
                                    return;
                                } else if (i != themeActivity.G) {
                                    i5 = themeActivity.pauseOnRecordRow;
                                    if (i != i5) {
                                        i6 = themeActivity.pauseOnMediaRow;
                                        if (i == i6) {
                                            ftbVar.f(jh6.M0(2131747090, null), uma.B0, true);
                                            return;
                                        } else if (i != themeActivity.E) {
                                            i7 = themeActivity.sensitiveContentRow;
                                            if (i == i7) {
                                                ftbVar.g(jh6.M0(2131744980, null), jh6.M0(2131744979, null), themeActivity.getMessagesController().h5(), true, true);
                                                return;
                                            }
                                            return;
                                        } else {
                                            ftbVar.g(jh6.M0(2131751397, "DirectShare"), jh6.M0(2131751396, "DirectShareInfo"), uma.t0, false, true);
                                            return;
                                        }
                                    }
                                    ftbVar.g(jh6.M0(2131747089, null), jh6.M0(2131747088, "PauseMusicOnRecordInfo"), uma.A0, true, true);
                                    return;
                                } else {
                                    ftbVar.g(jh6.M0(2131747911, "NextMediaTap"), jh6.M0(2131747910, "NextMediaTapInfo"), uma.p0, true, true);
                                    return;
                                }
                            } else {
                                ftbVar.g(jh6.M0(2131746083, "RaiseToSpeak"), jh6.M0(2131746082, "RaiseToSpeakInfo"), uma.n0, true, true);
                                return;
                            }
                        }
                        ((l01) view).setProgress(jwb.q);
                        return;
                    }
                    yk5 yk5Var = (yk5) view;
                    if (i == themeActivity.X) {
                        yk5Var.setText(jh6.M0(2131753774, "AutoNightSchedule"));
                        return;
                    } else if (i == themeActivity.e0) {
                        yk5Var.setText(jh6.M0(2131753781, "AutoNightBrightness"));
                        return;
                    } else if (i == themeActivity.h0) {
                        yk5Var.setText(jh6.M0(2131753775, "AutoNightPreferred"));
                        return;
                    } else if (i == themeActivity.y) {
                        yk5Var.setText(jh6.M0(2131745639, "SETTINGS"));
                        return;
                    } else if (i == themeActivity.j0) {
                        if (themeActivity.f == 3) {
                            yk5Var.setText(jh6.M0(2131752814, "BuildMyOwnTheme"));
                            return;
                        } else {
                            yk5Var.setText(jh6.M0(2131751970, "ColorTheme"));
                            return;
                        }
                    } else if (i == themeActivity.x) {
                        yk5Var.setText(jh6.M0(2131743763, "TextSizeHeader"));
                        return;
                    } else if (i == themeActivity.m0) {
                        yk5Var.setText(jh6.M0(2131752184, "ChatList"));
                        return;
                    } else if (i == themeActivity.k0) {
                        yk5Var.setText(jh6.M0(2131752815, "BubbleRadius"));
                        return;
                    } else if (i == themeActivity.t0) {
                        yk5Var.setText(jh6.M0(2131752181, "ChatListSwipeGesture"));
                        return;
                    } else if (i == themeActivity.w0) {
                        yk5Var.setText(jh6.M0(2131745301, "SelectTheme"));
                        return;
                    } else if (i == themeActivity.I0) {
                        yk5Var.setText(jh6.M0(2131754225, null));
                        return;
                    } else if (i == themeActivity.G0) {
                        yk5Var.setText(jh6.M0(2131747423, "OtherSettings"));
                        return;
                    } else if (i == themeActivity.F0) {
                        yk5Var.setText(jh6.M0(2131748387, "MediaAndSoundSettings"));
                        return;
                    } else {
                        return;
                    }
                }
                kzb kzbVar = (kzb) view;
                if (i == themeActivity.S) {
                    String M06 = jh6.M0(2131753779, "AutoNightDisabled");
                    if (jwb.o == 0) {
                        z2 = true;
                    }
                    kzbVar.a(M06, z2, true);
                    return;
                } else if (i == themeActivity.T) {
                    String M07 = jh6.M0(2131753773, "AutoNightScheduled");
                    if (jwb.o == 1) {
                        z2 = true;
                    }
                    kzbVar.a(M07, z2, true);
                    return;
                } else if (i == themeActivity.U) {
                    String M08 = jh6.M0(2131753782, "AutoNightAdaptive");
                    if (jwb.o == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (themeActivity.V != -1) {
                        z2 = true;
                    }
                    kzbVar.a(M08, z, z2);
                    return;
                } else if (i == themeActivity.V) {
                    String M09 = jh6.M0(2131753772, "AutoNightSystemDefault");
                    if (jwb.o != 3) {
                        z3 = false;
                    }
                    kzbVar.a(M09, z3, false);
                    return;
                } else {
                    return;
                }
            }
            rtb rtbVar = (rtb) view;
            rtbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                rtbVar.setText(jh6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (jwb.q * 100.0f))));
                return;
            } else if (i == themeActivity.a0) {
                rtbVar.setText(ThemeActivity.y0());
                return;
            } else if (i == themeActivity.v0) {
                rtbVar.setText(jh6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.H0) {
                rtbVar.setText(jh6.M0(2131748592, "LiteModeInfo"));
                return;
            } else {
                rtbVar.setFixedSize(12);
                rtbVar.setText("");
                return;
            }
        }
        avb avbVar = (avb) view;
        i2 = themeActivity.nightThemeRow;
        if (i == i2) {
            if (jwb.o != 0 && jwb.J != null) {
                avbVar.c(jh6.M0(2131753770, null), jwb.B0(), false, false);
            } else {
                avbVar.c(jh6.M0(2131753770, null), jh6.M0(2131753769, null), false, false);
            }
        } else if (i == themeActivity.b0) {
            int i20 = jwb.r;
            int i21 = i20 / 60;
            avbVar.c(jh6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i21), Integer.valueOf(i20 - (i21 * 60))), false, true);
        } else if (i == themeActivity.c0) {
            int i22 = jwb.s;
            int i23 = i22 / 60;
            avbVar.c(jh6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i23), Integer.valueOf(i22 - (i23 * 60))), false, false);
        } else if (i == themeActivity.Z) {
            avbVar.c(jh6.M0(2131753767, "AutoNightUpdateLocation"), jwb.w, false, false);
        } else if (i == themeActivity.R) {
            int i24 = li7.e1().getInt("sortContactsBy", 0);
            if (i24 == 0) {
                M02 = jh6.M0(2131751559, "Default");
            } else if (i24 == 1) {
                M02 = jh6.M0(2131744937, "FirstName");
            } else {
                M02 = jh6.M0(2131744936, "LastName");
            }
            avbVar.c(jh6.M0(2131744941, "SortBy"), M02, false, true);
        } else if (i == themeActivity.Q) {
            avbVar.b(jh6.M0(2131748994, "ImportContacts"), true);
        } else if (i == themeActivity.L) {
            int i25 = uma.n1;
            if (i25 == 0) {
                M0 = jh6.M0(2131751325, "DistanceUnitsAutomatic");
            } else if (i25 == 1) {
                M0 = jh6.M0(2131751324, "DistanceUnitsKilometers");
            } else {
                M0 = jh6.M0(2131751323, "DistanceUnitsMiles");
            }
            String M010 = jh6.M0(2131751326, "DistanceUnits");
            boolean z4 = themeActivity.P0;
            if (themeActivity.E0 < 0) {
                z3 = false;
            }
            avbVar.c(M010, M0, z4, z3);
            themeActivity.P0 = false;
        } else if (i == themeActivity.M) {
            avbVar.c(jh6.M0(2131745455, null), q3a.a().a, themeActivity.Q0, false);
        } else if (i == themeActivity.N) {
            String M011 = jh6.M0(2131748166, null);
            if (uma.q0) {
                i3 = 2131748164;
            } else {
                i3 = 2131748165;
            }
            avbVar.c(M011, jh6.M0(i3, null), themeActivity.O0, false);
            themeActivity.O0 = false;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ?? frameLayout;
        int i2;
        int i3;
        float f;
        zwb zwbVar;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        iq5 iq5Var;
        int i7;
        int i8;
        int i9 = 3;
        float f2 = 21.0f;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                zwbVar = new avb(context);
                break;
            case 2:
                zwbVar = new rtb(context);
                break;
            case 3:
                zwbVar = new mka(context, (gp9) null);
                break;
            case 4:
                frameLayout = new FrameLayout(context);
                frameLayout.setWillNotDraw(false);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                hxb.X(textView, jwb.G6, null);
                zr8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (jh6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                boolean z3 = jh6.a0;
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
                frameLayout.addView(textView, b1f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(context);
                frameLayout.b = imageView;
                hxb.s(imageView, jwb.Bi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131232789);
                if (!jh6.a0) {
                    i9 = 5;
                }
                frameLayout.addView(imageView, b1f.d(19, 14.0f, i9 | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                zwbVar = frameLayout;
                break;
            case 5:
                zwbVar = new yk5(context);
                break;
            case 6:
                zwbVar = new wwb(this, context);
                break;
            case 7:
                zwbVar = new ftb(context);
                break;
            case 8:
                zwbVar = new axb(themeActivity, context);
                break;
            case 9:
                frameLayout = new xwb(context, (byte) 0);
                frameLayout.b = new mc2[2];
                frameLayout.setOrientation(0);
                frameLayout.setPadding(am.M(21.0f), am.M(10.0f), am.M(21.0f), 0);
                int i11 = 0;
                while (true) {
                    mc2[] mc2VarArr = (mc2[]) frameLayout.b;
                    if (i11 < mc2VarArr.length) {
                        if (i11 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mc2 mc2Var = new mc2(context, (byte) 0);
                        mc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        mc2Var.e = textPaint;
                        mc2Var.setWillNotDraw(false);
                        mc2Var.c = z;
                        if (z) {
                            i4 = 2131752182;
                        } else {
                            i4 = 2131752183;
                        }
                        mc2Var.setContentDescription(jh6.M0(i4, null));
                        textPaint.setTextSize(am.M(13.0f));
                        lc2 lc2Var = new lc2(mc2Var, context);
                        mc2Var.d = lc2Var;
                        lc2Var.setSize(am.M(20.0f));
                        mc2Var.addView(lc2Var, b1f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z4 = uma.k1;
                        if (!z ? !z4 : z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        lc2Var.a(z2, false);
                        mc2VarArr[i11] = mc2Var;
                        mc2 mc2Var2 = ((mc2[]) frameLayout.b)[i11];
                        if (i11 == 1) {
                            i5 = 10;
                        } else {
                            i5 = 0;
                        }
                        frameLayout.addView(mc2Var2, b1f.m(0.5f, -1, -1, i5, 0, 0));
                        ((mc2[]) frameLayout.b)[i11].setOnClickListener(new x6((byte) 3, frameLayout, z));
                        i11++;
                    } else {
                        zwbVar = frameLayout;
                        break;
                    }
                }
            case 10:
                zwbVar = new cw7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                ywb ywbVar = new ywb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = ywbVar;
                ywbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view = themeActivity.c;
                view.setLayoutParams(new lf9(-1, am.M(148.0f)));
                zwbVar = view;
                break;
            case 12:
                final zwb zwbVar2 = new zwb(context, null, (byte) 0);
                zwbVar2.setFocusable(false);
                zwbVar2.setItemAnimator(null);
                zwbVar2.setLayoutAnimation(null);
                zwbVar2.setPadding(am.M(11.0f), 0, am.M(11.0f), 0);
                zwbVar2.setClipToPadding(false);
                pa6 pa6Var = new pa6();
                pa6Var.i1(0);
                zwbVar2.setLayoutManager(pa6Var);
                final g0 g0Var = new g0(themeActivity, context);
                zwbVar2.setAdapter(g0Var);
                zwbVar2.setOnItemClickListener(new me9() {
                    @Override
                    public final void d(int i12, View view2) {
                        iwb C0;
                        boolean z5;
                        boolean z6;
                        boolean z7;
                        boolean z8;
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b = themeActivity2.f;
                        if (b == 1) {
                            C0 = jwb.J;
                        } else {
                            C0 = jwb.C0();
                        }
                        iwb iwbVar = C0;
                        g0 g0Var2 = g0Var;
                        if (i12 == g0Var2.b() - 1) {
                            if (b == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            themeActivity2.presentFragment(new zyb(iwbVar, false, 1, false, z8));
                        } else {
                            hwb hwbVar = (hwb) g0Var2.e.get(i12);
                            int i13 = iwbVar.Z;
                            int i14 = hwbVar.a;
                            if (i13 != i14) {
                                if (b == 1) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                jwb.K1(iwbVar, z7, i14, view2);
                                p14.q(iwbVar, hwbVar.a);
                                jwb.M1(themeActivity2);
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
                                themeActivity2.presentFragment(new zyb(iwbVar, false, 1, z5, z6));
                            }
                        }
                        int left = view2.getLeft();
                        int right = view2.getRight();
                        int M = am.M(52.0f);
                        int i15 = left - M;
                        zwb zwbVar3 = zwbVar2;
                        if (i15 < 0) {
                            zwbVar3.A0(i15, 0, null);
                        } else {
                            int i16 = right + M;
                            if (i16 > zwbVar3.getMeasuredWidth()) {
                                zwbVar3.A0(i16 - zwbVar3.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = zwbVar3.getChildCount();
                        for (int i17 = 0; i17 < childCount; i17++) {
                            View childAt = zwbVar3.getChildAt(i17);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                zwbVar2.setOnItemLongClickListener((oe9) new n4a(this, g0Var, (byte) 12));
                zwbVar2.setLayoutParams(new lf9(-1, am.M(62.0f)));
                zwbVar = zwbVar2;
                break;
            case 13:
                zwbVar = new uwb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                zwbVar = new btb(context);
                break;
            case 15:
                i6 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                zwbVar = new uob(context, i6);
                break;
            case 16:
                iq5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View gb8Var = new gb8(context, iq5Var, 0);
                gb8Var.setImportantForAccessibility(4);
                zwbVar = gb8Var;
                break;
            case 17:
                View if3Var = new if3(context, themeActivity, themeActivity.f);
                if3Var.setFocusable(false);
                if3Var.setLayoutParams(new lf9(-1, -2));
                zwbVar = if3Var;
                break;
            case 19:
                zwbVar = new fa9(context, false);
                break;
            case 20:
                i7 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ?? ye9Var = new ye9(context, null);
                ye9Var.g3 = new ArrayList();
                ye9Var.i3 = i7;
                ye9Var.setPadding(0, am.M(12.0f), 0, am.M(12.0f));
                ye9Var.setFocusable(false);
                ye9Var.setItemAnimator(null);
                ye9Var.setLayoutAnimation(null);
                pa6 pa6Var2 = new pa6(0, false);
                ye9Var.h3 = pa6Var2;
                ye9Var.setLayoutManager(pa6Var2);
                ye9Var.setAdapter(new is(ye9Var, (byte) 0));
                ye9Var.i(new js(ye9Var, (byte) 0));
                ye9Var.setOnItemClickListener(new hs((Object) ye9Var, themeActivity, context, (byte) 0));
                ye9Var.G1();
                zwbVar = ye9Var;
                break;
            case 21:
                i8 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                zwbVar = new va8(i8, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new zf9(zwbVar);
    }

    @Override
    public final void y(zf9 zf9Var) {
        boolean z;
        if (zf9Var.f == 4) {
            kzb kzbVar = (kzb) zf9Var.a;
            if (zf9Var.b() == jwb.o) {
                z = true;
            } else {
                z = false;
            }
            kzbVar.setTypeChecked(z);
        }
    }
}
