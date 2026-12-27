package defpackage;

import java.io.IOException;
public class z0h extends IOException {
    public static z0h a() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static z0h b() {
        return new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static z0h c() {
        return new IOException("Protocol message had invalid UTF-8.");
    }
}
