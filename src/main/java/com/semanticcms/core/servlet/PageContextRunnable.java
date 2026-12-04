/*
 * semanticcms-core-servlet - Java API for modeling web page content and relationships in a Servlet environment.
 * Copyright (C) 2016, 2017, 2021, 2022, 2026  AO Industries, Inc.
 *     support@aoindustries.com
 *     7262 Bull Pen Cir
 *     Mobile, AL 36695
 *
 * This file is part of semanticcms-core-servlet.
 *
 * semanticcms-core-servlet is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * semanticcms-core-servlet is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with semanticcms-core-servlet.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.semanticcms.core.servlet;

import com.aoapps.lang.concurrent.ThreadLocalsRunnable;
import com.aoapps.lang.concurrent.ThreadLocalsTaskWrapper;

/**
 * Maintains current page context for the provided runnable.
 *
 * @deprecated  current page context is now automatically maintained via {@link ThreadLocalsTaskWrapper}
 */
@Deprecated(forRemoval = true) // TODO: Remove once a new version of ao-concurrent is released
public class PageContextRunnable extends ThreadLocalsRunnable {

  @SuppressWarnings("removal")
  public PageContextRunnable(Runnable task) {
    super(task, PageContextCallable.threadLocals);
  }
}
