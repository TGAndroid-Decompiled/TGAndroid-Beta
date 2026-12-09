package defpackage;

import java.util.Calendar;
public final class xn0 implements xx7 {
    public final byte a;
    public final long b;
    public final Calendar c;
    public final int d;

    public xn0(long j, Calendar calendar, int i, byte b) {
        this.a = b;
        this.b = j;
        this.c = calendar;
        this.d = i;
    }

    @Override
    public final String d(int i) {
        byte b = this.a;
        int i2 = this.d;
        Calendar calendar = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return kh6.M0(2131748266, "MessageScheduleToday");
                }
                long j2 = (i * 86400000) + j;
                calendar.setTimeInMillis(j2);
                if (calendar.get(1) == i2) {
                    return kh6.D0().v0().format(j2);
                }
                return kh6.D0().x0().format(j2);
            default:
                if (i == 0) {
                    return kh6.M0(2131748266, null);
                }
                long j3 = (i * 86400000) + j;
                calendar.setTimeInMillis(j3);
                if (calendar.get(1) == i2) {
                    return kh6.D0().z0().format(j3) + " " + kh6.D0().v0().format(j3);
                }
                return kh6.D0().x0().format(j3);
        }
    }
}
