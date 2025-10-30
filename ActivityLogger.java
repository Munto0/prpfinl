package com.dt180g.project.support;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * writes to a single {@link ConsoleHandler} and optionally sleeps between prints.
 * @author Muntaser Ibrahim
 */
public final class ActivityLogger {
    /** Singleton instance. */
    public static final ActivityLogger INSTANCE = new ActivityLogger();

    private static final String LOGGER_NAME = "DT180G.Project.ActivityLogger";
    private final Logger logger;

    private ActivityLogger() {
        logger = Logger.getLogger(LOGGER_NAME);
        logger.setUseParentHandlers(false);           // avoid duplicate console output
        logger.setLevel(Level.ALL);

        // Ensure exactly one ConsoleHandler is attached
        if (logger.getHandlers().length == 0) {
            ConsoleHandler handler = new ConsoleHandler();
            handler.setLevel(Level.ALL);
            logger.addHandler(handler);
        }
    }

    /** Log round/level information. */
    public void logRoundInfo(final String message) {
        performLog(Level.INFO, message);
    }

    /** Log ability/attack announcements before they are executed. */
    public void logAttack(final String message) {
        performLog(Level.INFO, message);
    }

    /** Log damage results after mitigation. */
    public void logDamage(final String message) {
        performLog(Level.WARNING, message);
    }

    /** Log healing results. */
    public void logHealing(final String message) {
        performLog(Level.INFO, message);
    }

    /** Log character deaths. */
    public void logDeath(final String message) {
        performLog(Level.SEVERE, message);
    }

    /** Generic info logger, for miscellaneous messages. */
    public void logGeneral(final String message) {
        performLog(Level.INFO, message);
    }

    /* internals */

    private void performLog(final Level level, final String message) {
        logger.log(level, message);
        delayExecution();
    }

    private void delayExecution() {
        if (!AppConfig.USE_SLEEP_DELAY) {
            return;
        }
        try {
            Thread.sleep(AppConfig.SLEEP_DELAY);
        } catch (InterruptedException e) {
            // As specified in the assignment
            System.out.println(e.getStackTrace());
            Thread.currentThread().interrupt();
        }
    }
}
