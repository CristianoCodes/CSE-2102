import { render, screen } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import App from './App';

beforeEach(() => {
  window.history.pushState({}, '', '/');
});

test('renders My Questions', () => {
  render(<App />);
  expect(screen.getByText(/My Questions/i)).toBeInTheDocument();
});

test('renders the mascot question', () => {
  render(<App />);
  expect(
    screen.getByText(/What species is the official mascot/i)
  ).toBeInTheDocument();
});

test('selects the "Hartford" radio button', async () => {
  render(<App />);
  const hartford = screen.getByRole('radio', { name: "Hartford" });
  await userEvent.click(hartford);
  expect(hartford).toBeChecked();
});

test('selects the "Storrs" radio button', async () => {
  render(<App />);
  const storrs = screen.getByRole('radio', { name: "Storrs" });
  await userEvent.click(storrs);
  expect(storrs).toBeChecked();
});

test('does not show an alert when an answer is clicked', async () => {
  const alertMock = vi.spyOn(window, 'alert').mockImplementation(() => {});
  render(<App />);

  await userEvent.click(screen.getByRole('radio', { name: "Storrs" }));

  expect(alertMock).not.toHaveBeenCalled();
  alertMock.mockRestore();
});

test('score goes up for a correct answer', async () => {
  render(<App />);
  await userEvent.click(screen.getByRole('radio', { name: "Storrs" }));
  await userEvent.click(screen.getByRole('button', { name: /Done/i }));

  expect(screen.getByText(/Total score: 1\/10/)).toBeInTheDocument();
});

test('score goes back down when a correct answer is changed to a wrong one', async () => {
  render(<App />);
  await userEvent.click(screen.getByRole('radio', { name: "Storrs" }));
  await userEvent.click(screen.getByRole('radio', { name: "Hartford" }));
  await userEvent.click(screen.getByRole('button', { name: /Done/i }));

  expect(screen.getByText(/Total score: 0\/10/)).toBeInTheDocument();
});
test('score adds up across several questions', async () => {
  render(<App />);
  await userEvent.click(screen.getByRole('radio', { name: "Storrs" }));
  await userEvent.click(screen.getByRole('radio', { name: "1881" }));
  await userEvent.click(screen.getByRole('button', { name: /Done/i }));

  expect(screen.getByText(/Total score: 2\/10/)).toBeInTheDocument();
});

test('"Try again" returns to a fresh quiz', async () => {
  render(<App />);
  await userEvent.click(screen.getByRole('radio', { name: "Storrs" }));
  await userEvent.click(screen.getByRole('button', { name: /Done/i }));
  await userEvent.click(screen.getByRole('button', { name: /Try again/i }));

  expect(screen.getByText(/My Questions/i)).toBeInTheDocument();
  expect(screen.getByRole('radio', { name: "Storrs" })).not.toBeChecked();
});