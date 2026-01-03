
package ma.bibliotheque.util;

import java.util.Date;
import java.util.concurrent.TimeUnit;

public class DateUtils {

    // Ajoute des jours à la date actuelle
    public static Date plusDays(int days) {
        return new Date(System.currentTimeMillis() + TimeUnit.DAYS.toMillis(days));
    }

    // Calcule le nombre de jours entre deux dates
    public static long daysBetween(Date start, Date end) {
        long diff = end.getTime() - start.getTime();
        return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
    }
}
